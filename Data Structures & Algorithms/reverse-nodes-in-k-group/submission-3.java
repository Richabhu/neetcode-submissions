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
        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode prev = dummy;
        while(true) {
            // check if k nodes exist
            ListNode curr = prev;
            for(int i = 0;i<k && curr != null; i++) {
                curr = curr.next;
            }
            if(curr == null)
                return dummy.next;
            
            ListNode tail = prev.next;
             curr = prev.next;
            ListNode oldPrev = prev;

            for(int i = 0; i<k; i++) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            tail.next = curr;
            oldPrev.next = prev;
            prev = tail;
           
        }
        
    
    }
}

    // ListNode recur(ListNode head, int k) {
    //     ListNode curr = head, prev= null;

    //     for(int i = 0; i<k && curr != null ; i++) {
    //         ListNode next = curr.next;
    //         curr.next = prev;
    //         prev = curr;
    //         curr = next;
    //     }
    //     return prev;
    // }

