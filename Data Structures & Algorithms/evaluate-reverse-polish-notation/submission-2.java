class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int num2 = stack.pollFirst();
                int num1 = stack.pollFirst();
                int res = 0;

                switch (token) {
                    case "+":
                        res = num1+num2;
                        break;
                    case "-":
                        res = num1-num2;
                        break;
                    case "*":
                        res = num1*num2;
                        break;
                    case "/":
                        res = num1/num2;
                        break;
                    default:
                        throw new RuntimeException("Invalid operation");
                }
                stack.offerFirst(res);
            } else {
                stack.offerFirst(Integer.valueOf(token));
            }
        }

        return stack.pollFirst();
    }
}
