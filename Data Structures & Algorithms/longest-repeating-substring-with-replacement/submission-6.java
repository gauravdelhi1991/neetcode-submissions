class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> dp = new HashMap<>();

        int start = 0;
        int max = 0;
        int maxFreq = 0;

        for (int i = 0; i < s.length(); i++) {
            char chr = s.charAt(i);
            dp.put(chr, dp.getOrDefault(chr, 0) + 1);
            maxFreq = Math.max(maxFreq, dp.get(chr));

            while ((i-start+1)-maxFreq > k) {
                char sChr = s.charAt(start);
                dp.put(sChr, dp.getOrDefault(sChr, 1) - 1);
                start++;
            }

            max = Math.max(max, (i-start+1));
        }

        return max;
    }
}
