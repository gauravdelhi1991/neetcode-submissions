class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mem = new HashMap<>();

        for (String str : strs) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            mem.computeIfAbsent(new String(arr), k -> new ArrayList<>()).add(str);
        }

        return mem.values().stream().toList();
    }
}
