

/*
2

prev ->   3 -> 4 -> next

1 -> 2
3 -> 2
4 -> 1


map -> key , node 

*/

class Node{

    int key;
    int value;
    int count;
    Node prev, next;

    Node(int key,int value) {
        this.key = key;
        this.value = value;
        this.count = 0;
        this.prev = null;
        this.next = null;
        }
}

class LFUCache {

    
    Node tail ;
    Node head ;
    int capacity ;
    int count ;
    Map<Integer, Node> map;



    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.count = 0;
        this.map = new HashMap<>();
        this.tail = new Node(-1, -1);
        this.head = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;

        head.count = Integer.MAX_VALUE;
        tail.count = Integer.MIN_VALUE;

    }
    
    public int get(int key) {
         
        if(map.containsKey(key)) {
            Node node = map.get(key);
            int val = node.value;
            node.count++;

            assignAtCorrectPlace(node);

            return val;
        }
        return -1;
    }
    
    public void put(int key, int value) {

        if(map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            node.count++;

            assignAtCorrectPlace(node);
            return;
        }

        
      if(count >= capacity) {
          // evict tail.prev
          Node last = tail.prev;                                                             
          last.prev.next = tail;
          tail.prev = last.prev;                                                             
          map.remove(last.key);                                                            
          count--;
      }                                                                                      
   
      Node node = new Node(key, value);                                                      
      node.count = 1;                                                                      
      map.put(key, node);

      // insert just BEFORE the first node with count <= 1 (from tail side)                  
      // i.e., after all existing count=1 nodes (they are older = more LRU)
      Node curr = tail.prev;                                                                 
      while(curr.count <= node.count) {                                                    
          curr = curr.prev;                                                                  
      }                                                                                      
      Node after = curr.next;
      curr.next = node;                                                                      
      node.prev = curr;                                                                    
      node.next = after;
      after.prev = node;

      count++;

    }

    public void assignAtCorrectPlace(Node node) {
        // remove from current position
      node.prev.next = node.next;
      node.next.prev = node.prev;
                                                                                             
      // walk left from tail to find correct position
      Node curr = tail.prev;                                                                 
      while(curr.count <= node.count) {                                                    
          curr = curr.prev;
      }

      // insert node after curr
      Node after = curr.next;
      curr.next = node;                                                                      
      node.prev = curr;
      node.next = after;                                                                     
      after.prev = node;          
                                                                 
  }                     
}


/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */