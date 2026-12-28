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
    public ListNode mergeNodes(ListNode head) {
        ListNode newn = new ListNode(0);
        ListNode tail = newn;

        ListNode slow = head.next;
        ListNode fast = head.next;

        while (fast != null) {

            int sum = 0;

            while (fast != null && fast.val != 0) {
                sum += fast.val;
                fast = fast.next;
            }

            tail.next = new ListNode(sum);
            tail = tail.next;

            if (fast != null) {
                fast = fast.next;
            }

            slow = fast;
        }

        return newn.next;
    }
}