class CountSquares {

    Map<String, Integer> map = new HashMap<>();

    public CountSquares() {
        
    }
    
    public void add(int[] point) {
        String key = point[0] + "-" + point[1];
        map.put(key, map.getOrDefault(key, 0) + 1);
    }
    
    public int count(int[] point) {
        int count = 0;

        for (String key : map.keySet()) {
            String[] pstr = key.split("-");
            int px = Integer.valueOf(pstr[0]);
            int py = Integer.valueOf(pstr[1]);

            if (Math.abs(point[0] - px) == Math.abs(point[1] - py) && (point[0] - px) != 0 ) {
                String left = point[0] + "-" + py;
                if (map.containsKey(left)) {
                    String right = px + "-" + point[1];
                    if (map.containsKey(right)) {
                        count += 1*map.get(key)*map.get(left)*map.get(right);
                    }
                }
            }
        }

        return count;
    }
}
