/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp = head;

        while (temp != null && temp.next != null) {
            int div = divisor(temp.val, temp.next.val);

            ListNode mid = new ListNode(div);
            mid.next = temp.next;
            temp.next = mid;
            temp = mid.next;
        }

        return head;
    }

    private int divisor(int val1, int val2) {
        int min = Math.min(val1, val2);

        while (min > 0) {
            if (val1%min == 0 && val2%min == 0) {
                return min;
            }

            min--;
        }

        return 1;
    }
}