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
    public ListNode mergeKLists(ListNode[] lists) {

        ListNode head = new ListNode(-1);
        
        PriorityQueue<ListNode> que = new PriorityQueue<>((a,b) -> a.val - b.val);
        for(ListNode node: lists) {
            if(node != null)
                que.add(node);
        }

        ListNode curr = head;
        while(!que.isEmpty()) {
            ListNode node = que.poll();
            curr.next = node;
            if(node.next != null)
                que.add(node.next);
            curr = curr.next;
        }



        return head.next;



        
    }
}
