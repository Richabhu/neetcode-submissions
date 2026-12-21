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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode curr = head, prevHead = null, next = head;

        ListNode newHead = null;
        ListNode prev = null;

        while(curr != null) {
            
            ListNode check = curr;

            int i = 0;
            while(check != null && i<k-1) {
                check = check.next;
                i++;
            }

            if(check == null) {
                return newHead == null? head: newHead;
            }

            
            ListNode prevCurr = curr;

            i=0;
            while(i<k) {
                curr = next;
                next = curr.next;
                curr.next = prev; 
                prev = curr;
                i++;
            }

            if(prevHead == null) 
                newHead = curr;
            else
                prevHead.next = curr;

            prevHead = prevCurr;
             prevHead.next = next;
            prev = null;
            prev = prevHead;
            curr = next;
            
        }

        return newHead == null? head: newHead;
    }
}
