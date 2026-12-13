class TimeMap {
    private final Map<String, TreeMap<Integer, String>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        TreeMap<Integer, String> history = map.computeIfAbsent(key, k-> new TreeMap<>());
        history.put(timestamp, value);

    }
    
    public String get(String key, int timestamp) {
        TreeMap<Integer, String> history = map.get(key);

        if ( history == null ) return "";
        Map.Entry<Integer, String> entry = history.floorEntry(timestamp);
        if(entry == null) {
            return "";
        }
        return entry.getValue();
    }
}
