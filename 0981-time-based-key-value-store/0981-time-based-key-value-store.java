class TimeMap {

    Map<String, TreeMap<Integer, String>> db;
    public TimeMap() {
        db = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        db.computeIfAbsent(key, k-> new TreeMap<>()).put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        if (!db.containsKey(key)) return "";
        var floorEntry = db.get(key).floorEntry(timestamp);
        return floorEntry == null? "" : floorEntry.getValue();
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */