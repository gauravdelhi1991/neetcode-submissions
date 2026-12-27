class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        if (num1.equals("1")) return num2;
        if (num2.equals("1")) return num1;

        String row = "";

        for (int i = num2.length() - 1; i >= 0; i--) {
            StringBuilder strb = new StringBuilder();
            int carry = 0;
            for (int j = num1.length() - 1; j >= 0; j--) {
                int sum = carry + (num2.charAt(i) - '0')*(num1.charAt(j) - '0');
                carry = sum/10;
                strb.insert(0, sum%10);
            }

            if (carry > 0) {
                strb.insert(0, ""+carry);
            }

            for (int k = (num2.length() - i); k > 1; k--) {
                strb.append("0");
            }

            String cur = strb.toString();

            int rowc = row.length() - 1;
            int curc = cur.length() - 1;

            //System.out.println(String.format("First cur: %s, %d - %d", cur, rowc, curc));

            carry = 0;
            StringBuilder res = new StringBuilder();
            while (rowc >= 0 || curc >= 0 || carry > 0) {
                int sum = carry + (rowc < 0 ? 0 : row.charAt(rowc) - '0') + (curc < 0 ? 0 : cur.charAt(curc) - '0');
                //System.out.println(String.format("Second sum: %d", sum));

                carry = sum/10;
                res.insert(0, sum%10);
                rowc--;
                curc--;
            }

            row = res.toString();
        }

        return row;

    }
}
