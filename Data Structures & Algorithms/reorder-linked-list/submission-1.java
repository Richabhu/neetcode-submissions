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
    public void reorderList(ListNode head) {
        ListNode slow = head, fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        
        ListNode secHalfCurr = rev(slow.next);
        slow.next = null;

        ListNode curr = head;

        while(curr != null && secHalfCurr != null) {
            ListNode next = curr.next;
            curr.next = secHalfCurr;
            ListNode secHalfNext = secHalfCurr.next;
            secHalfCurr.next = next;
            curr = next;
            secHalfCurr = secHalfNext;
        }
    }

    public ListNode rev(ListNode head) {
        ListNode curr = head, prev = null;
        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev; 
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
