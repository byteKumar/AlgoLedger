class RandomizedSet {
    private final List<Integer> values = new ArrayList<>();
    private final Map<Integer, Integer> indexof = new HashMap<>();
    private final Random random = new Random();
    public RandomizedSet() {}
    public boolean insert(int val) {
        if(indexof.containsKey(val)) return false;
        indexof.put(val,values.size());
        values.add(val);
        return true;
    }
    public boolean remove(int val) {
        Integer index = indexof.get(val);
        if(index==null) return false;
        int lastIndex = values.size()-1;
        int lastValue = values.get(lastIndex);
        indexof.put(lastValue, index);
        values.set(index, lastValue);
        values.remove(lastIndex);
        indexof.remove(val);
        return true;
    }
    public int getRandom() {
        int index = random.nextInt(values.size());
        return values.get(index);
    }
}
