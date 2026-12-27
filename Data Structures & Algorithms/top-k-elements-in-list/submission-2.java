class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        SortedMap<Integer, List<Integer>> map = new TreeMap<>((a, b) -> Integer.compare(a, b) * -1);

        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            map.computeIfAbsent(entry.getValue(), key -> new ArrayList<>()).add(entry.getKey());
        }

        int cur = 0;
        int[] res = new int[k];

        for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
            for (Integer key : entry.getValue()) {
                res[cur++] = key;
                if (cur == k) {
                    break;
                }
            }
            if (cur == k) {
                break;
            }
        }

        return res;
    }
}
