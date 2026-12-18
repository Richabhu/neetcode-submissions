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

// class Solution {
//     public ListNode reverseKGroup(ListNode head, int k) {
//         ListNode dummy = new ListNode(-1);
//         dummy.next = head;

//         ListNode prev = dummy;
//         while(true) {
//             // check if k nodes exist
//             ListNode check = prev;
//             for(int i = 0;i<k && check != null; i++) {
//                 check = check.next;
//             }
//             if(check == null)
//                 return dummy.next;
            
//             ListNode tail = prev.next;
//             ListNode curr = prev.next;
//             ListNode oldPrev = prev;

//             for(int i = 0; i<k; i++) {
//                 ListNode next = curr.next;
//                 curr.next = prev;
//                 prev = curr;
//                 curr = next;
//             }
//             tail.next = curr;
//             oldPrev.next = prev;
//             oldPrev = prev;
           
//         }
//         return dummy.next;
//     }
// }


class Solution {
      public ListNode reverseKGroup(ListNode head, int k) {
          ListNode dummy = new ListNode(-1);
          dummy.next = head;                                                                                                                                                                                         
   
          ListNode prev = dummy;                                                                                                                                                                                     
          while (true) {                                                                                                                                                                                           
              ListNode check = prev;
              for (int i = 0; i < k; i++) {
                  check = check.next;                                                                                                                                                                                
                  if (check == null) return dummy.next;
              }                                                                                                                                                                                                      
                                                                                                                                                                                                                   
              ListNode tail = prev.next;
              ListNode curr = prev.next;
              ListNode oldPrev = prev;
              prev = null;                                                                                                                                                                                           
   
              for (int i = 0; i < k; i++) {                                                                                                                                                                          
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