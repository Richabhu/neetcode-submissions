class LRUCache {

    LinkedList<Integer> list;
    int capacity;
    Map<Integer, Integer> map;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.list = new LinkedList<>();
        map = new HashMap<>();
        
    }
    
    public int get(int key) {
        if(map.containsKey(key)){   
            list.remove(Integer.valueOf(key));
            list.add(key); // added end of list
            return map.get(key);
        }
            
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {
            map.put(key, value);
            list.remove(Integer.valueOf(key));
            list.add(key);
            return;
        } 

        if(list.size() >= capacity) {
            map.remove(list.get(0));
            list.remove(0);
         
            
        }
        list.add(key);
         map.put(key, value);
        
    }
}
