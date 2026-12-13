

class LRUCache {

    class Node{ 
        int key, value;
        Node prev , next;

        Node(int key, int val ){
            this.key = key;
            this.value = val;
        }
    }

    int capacity;
    Map<Integer, Node> map = new HashMap<>();
    Node head, tail;
    

    public LRUCache(int capacity) {

        this.capacity = capacity;
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
        map = new HashMap<>();
        
    }
    
    public int get(int key) {
        if(map.containsKey(key)) {
            Node node = map.get(key);
            delete(node);
            addToEnd(node);
            return node.value;
        } 
        return -1;

    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {
             Node node = map.get(key);
             node.value = value;
             delete(node);
            addToEnd(node);
            return;
        } 
        if(capacity == map.size()) {
            // delete first node
            Node temp = head.next;
            map.remove(temp.key);
            delete(temp);
        } 
        Node node = new Node(key, value);
        map.put(key, node);
        addToEnd(node);
    }

    void delete(Node node) {

        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
    }

    void addToEnd(Node node) {
        Node temp = tail.prev;
        temp.next = node;
        node.prev = temp;
        node.next = tail;
        tail.prev = node;
    }
}
