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
    public ListNode deleteMiddle(ListNode head) {
        
        ListNode sp = head;
        ListNode fp = head;
        ListNode temp = head;
        while(fp != null && fp.next != null) {
            temp = sp;
            sp = sp.next;
            fp = fp.next.next;
        }

        if(temp.next == null) {
            return null;
        }

        temp.next = temp.next.next;
        return head;

    }
}