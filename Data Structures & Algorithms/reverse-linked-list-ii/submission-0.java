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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode curr = head, prev = null;

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        int c = 1;

        while(c < left) {
            prev = curr;
            curr = curr.next;
            c++;
           
        }

        curr = reverse(curr, right-left);

        if(prev != null)
            prev.next = curr;
        else
            dummy.next = curr;
        return dummy.next;
        
    }

    public ListNode reverse(ListNode head, int count) {
        
        ListNode curr = head, prev = null;

        while(count >= 0 && curr != null) {
            ListNode next = curr.next;
            curr.next = prev; 
            prev = curr;
            curr = next;
            count--;
        }
        head.next = curr;
        return prev;
    }
}