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

        while(temp.next != null){
           ListNode nextNode = temp.next;

            int gcd = gcd(temp.val, nextNode.val);
            ListNode newn = new ListNode(gcd);

            temp.next = newn;
            newn.next = nextNode;

            temp = nextNode;
        }
        return head;
    }
    public int gcd(int a,int b){
            if(b == 0) return a;
            else return gcd(b,a%b);
    }
}