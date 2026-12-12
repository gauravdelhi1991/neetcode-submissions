class Solution {
    public String findKthBit(int n, int k) {
        String answer = "0";

        while ( n > 1) {
            StringBuilder sb = new StringBuilder();

            sb.append(answer).append('1').append(reverse(flip(answer)));

            answer = sb.toString();

            n--;
        }

        return ""+answer.charAt(k - 1);
    }

    private String reverse(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }

        return sb.toString();
    }

    private String flip(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            sb.append(s.charAt(i) == '0' ? '1' : '0');
        }

        return sb.toString();
    }
}
