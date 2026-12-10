/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        
        if(head == null)
            return null;

        Node curr = head;
        Node newHead = new Node(-1);
        Node newCurr = newHead;

        Map<Node, Node> randomMap = new HashMap<>();
        Map<Node, Node> orgMap = new HashMap<>();

        while(curr != null) {
            randomMap.put(curr, curr.random);
            Node temp = new Node(curr.val);
            orgMap.put(curr, temp);
            newCurr.next = temp;
            
            curr = curr.next;
            newCurr = newCurr.next;
        }

        newCurr = newHead;
        curr = head;

        while(curr != null) {
            Node rand = randomMap.get(curr);
            orgMap.get(curr).random = orgMap.get(rand);
            curr = curr.next;
        }
        return newHead.next;

    }
}
