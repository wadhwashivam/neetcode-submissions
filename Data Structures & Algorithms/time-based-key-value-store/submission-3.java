class TimeMap {
    private HashMap<String, List<Integer>> timeStamps;
    private HashMap<String, List<String>> values;

    public TimeMap() {
        timeStamps = new HashMap<>();
        values= new HashMap<>();    
    }
    
    public void set(String key, String value, int timestamp) {
        timeStamps.computeIfAbsent(key, new ArrayList<>()).put(key, timestamp);
        values.computeIfAbsent(key, new ArrayList<>()).put(key, value);
    }
    
    public String get(String key, int timestamp) {

        List<Integer> timeList = timeStamps.get(key);
        List<String> valueList = values.get(key);
    }
}
