class TimeMap {

    Map<String, List<Pair<Integer, String>>> timeMap;
    public TimeMap() {
        timeMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!timeMap.containsKey(key)) {
            timeMap.put(key, new ArrayList<>());
        }
        timeMap.get(key).add(new Pair(timestamp, value));
        
    }
    
    public String get(String key, int timestamp) {
        if(!timeMap.containsKey(key))
            return "";
        
        List<Pair<Integer, String>> list = timeMap.get(key);
       
        int low = 0; 
        int high = list.size() - 1;
        String res = "";

        while(low <= high) {

            int mid = low + (high - low) / 2;

            if(list.get(mid).getKey() == timestamp)
                return list.get(mid).getValue();

            if(list.get(mid).getKey() < timestamp) {
                res = timeMap.get(key).get(mid).getValue();
                low = mid+1;
            }  
            else
                high = mid-1;
        }
       
        return res;
    }
}
