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

    private static ListNode reverseLL(ListNode head,int k) {
        ListNode prev = null;
        ListNode curr = head;

        while(k > 0) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            k--;
        }
        return prev;
    }

    private static ListNode getKthNode(ListNode temp, int k) {
        k-=1;
        while(temp != null && k > 0) {
            k--;
            temp = temp.next;
        }
        return temp;
    }

   public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode prevLast = null;

        while(temp != null) {
            ListNode kthNode = getKthNode(temp,k);
            if(kthNode == null) {
                if(prevLast != null) {
                    prevLast.next = temp;
                }
                break;
            }
            ListNode nextNode = kthNode.next;
            kthNode.next = null;

            reverseLL(temp,k);

            if(temp == head) {
                head = kthNode;
            } else {
                prevLast.next = kthNode;
            }
            prevLast = temp;
            temp = nextNode;
        }
        return head;
    }
}