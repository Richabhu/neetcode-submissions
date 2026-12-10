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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode curr1 = l1, curr2 = l2;
        ListNode prev1 = null;
        int carry = 0;
        while(curr1 != null && curr2 != null) {
            int s = curr1.val + curr2.val + carry;
            if(s>=10) {
                carry = 1;
                s -= 10;
            } else 
                carry = 0;
            curr1.val = s;
            prev1 = curr1;
            curr1 = curr1.next;
            curr2 = curr2.next;
        }
        if(curr1 == null) {

            while(curr2!=null) {
                int s = curr2.val + carry;
                if(s >= 10) {
                    s = s-10;
                    carry = 1;
                } else 
                    carry = 0;
                prev1.next = curr2;
                curr2.val = s;
                prev1 = curr2;
                curr2 = curr2.next;
            }

        }
        if(curr2 == null) {
            while(curr1 != null) {
                int s = curr1.val + carry;
                if(s >= 10) {
                    s = s-10;
                    carry = 1;
                } else 
                    carry = 0;
                prev1.next = curr1;
                curr1.val = s;
                prev1 = curr1;
                curr1 = curr1.next;
            }
        }
        if(carry == 1)
        {
            prev1.next = new ListNode(carry);

        }
        return l1;
    }
}
