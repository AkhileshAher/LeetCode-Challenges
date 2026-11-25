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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null) {
            return head;
        }
        ListNode lp = head;
        ListNode rp = head.next;
        while(rp != null) {
            if(lp.val != rp.val) {
                lp.next = rp;
                lp = rp;
            }
            rp = rp.next;
        }
        lp.next = rp;
        return head;
    }
}