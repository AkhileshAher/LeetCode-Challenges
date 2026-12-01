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

        if (left == right) {
            return head;
        }

        ListNode temp = head;
        ListNode leftmost = null;
        for (int i = 1; i < left; i++) {
            leftmost = temp;
            temp = temp.next;
        }

        ListNode prev = null;
        ListNode curr = temp;
        for (int j = 0; j < (right - left + 1); j++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        temp.next = curr;
        if (leftmost == null) {
            return prev;
        }

        leftmost.next = prev;
        return head;
    }
}