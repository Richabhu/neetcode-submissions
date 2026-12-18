class LFUCache {

    /*
        this.capacity = 2
        head, tail
        map -> key, pos
        freqMap -> freq, Node

        head -> 1 -> 2 -> tail
    */

    int capacity;
    Map<Integer, Node> nodeMap;
    Map<Integer, DoublyLinkedList> freqMap;
    int lfuCount;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.nodeMap = new HashMap<>();
        this.freqMap = new HashMap<>();
        this.lfuCount = 1;
    }
    
    public int get(int key) {

        if(nodeMap.containsKey(key)){
            Node node = nodeMap.get(key);
            int val = node.value;
            int oldFreq = node.freq;

            node.freq++;
            freqMap.get(oldFreq).delete(node);
            if(oldFreq == lfuCount && freqMap.get(oldFreq).size() == 0)
                lfuCount++;

            if(!freqMap.containsKey(node.freq)) {
                freqMap.put(node.freq, new DoublyLinkedList());
            }
            freqMap.get(node.freq).addLast(node);


            return val;
        }
        return -1;
        
    }
    
    public void put(int key, int value) {
        Node node;
        if(!nodeMap.containsKey(key)) {

            node = new Node(key, value);

            if(this.capacity == nodeMap.size()) {

                // delete LFU ele

                DoublyLinkedList startNode = freqMap.get(lfuCount); // LRU is at first 
                Node lfuNode = startNode.left.right;
                startNode.delete(lfuNode);
                nodeMap.remove(lfuNode.key);
                // this.capacity--;
            } 

            // this.capacity++;
            nodeMap.put(key, node);
            if(!freqMap.containsKey(node.freq)) {
                freqMap.put(node.freq, new DoublyLinkedList());
            }
            freqMap.get(node.freq).addLast(node);
            lfuCount = 1;
            
        } else { // map contains ele

            node = nodeMap.get(key);
             node.value = value;
            int oldFreq = node.freq;
            node.freq++;
            freqMap.get(oldFreq).delete(node);
            if(oldFreq == lfuCount && freqMap.get(oldFreq).size() == 0)
                lfuCount++;

            if(!freqMap.containsKey(node.freq)) {
                freqMap.put(node.freq, new DoublyLinkedList());
            }
            freqMap.get(node.freq).addLast(node);
          
        }

      

        
    }
}

class Node{
    int key;
    int value;
    int freq;
    Node left, right;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
        this.freq = 1;
        left = null;
        right = null;
    }
}

class DoublyLinkedList{

    Node left;
     Node right;
    int size;

    DoublyLinkedList(){
        this.left = new Node(-1, -1);
        this.right = new Node(-1, -1);
        this.size = 0;
        left.right = right;
        right.left = left;

    }

    int size() {
        return this.size;
    }

    void addLast( Node node) {
        Node last = right.left;
        last.right = node;
        node.left = last;
        node.right = right;
        right.left = node;
        this.size++;
    }

    // void addFirst( Node node) {
    //     Node first = left.right;
    //     first.left = node;
    //     node.right = first;
    //     first.right = node;
    //     node.left = first;
    //     this.size++;
    // }

    void delete(Node node) {
        node.left.right = node.right;
        node.right.left = node.left;
        this.size--;
    }
}


/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */