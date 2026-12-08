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
        ListNode curr = head;
        while(curr != null && curr.next != null) {
            ListNode secLast = getSecLastNode(head);
            ListNode last = secLast.next;
            secLast.next = null;
            ListNode next = curr.next;
            curr.next = last;
            last.next = next;
            curr = next;
        }
    }

    public ListNode getSecLastNode(ListNode head) {
        while(head.next.next != null) 
            head = head.next;
        return head;
    }
}
