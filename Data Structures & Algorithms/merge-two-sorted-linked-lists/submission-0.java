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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        if(list1 == null)
            return list2;
        if(list2 == null)
            return list1;

        ListNode curr = null, head = null;
        ListNode temp1 = list1; 
        ListNode temp2 = list2;

        if(list1.val < list2.val) {
            head = list1;
            curr = list1;
            temp1 = list1.next;

        } else {
            head = list2;
            curr = list2;
            temp2 = list2.next;
        }



        while(temp1 != null && temp2 != null) {
            if(temp1.val < temp2.val) {
                curr.next = temp1;
                temp1 = temp1.next;
                curr = curr.next;
            } else {
                curr.next = temp2;
                temp2 = temp2.next;
                curr = curr.next;
            }
        }
        if(temp1 == null)
            curr.next = temp2;
        else
            curr.next = temp1;

        return head;


    }
}