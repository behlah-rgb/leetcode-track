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
    public boolean isPalindrome(ListNode head) {
        if (head.next == null) return true; // not needed

        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode prev = null, curr = head;
        while (curr != slow) {
            ListNode post = curr.next;
            curr.next = prev;
            prev = curr;
            curr = post;
        }

        if (fast != null) slow = slow.next; // moved it down because you need to change the middle for comparison only after you have the reversed half. if you do it before the reversal you will include the middle point!
        while (prev != null) {
            if (prev.val != slow.val) return false;
            slow = slow.next;
            prev = prev.next;
        }

        return true;
    }
}