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
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode prev = head;
        ListNode curr = head.next;
        ListNode post = curr.next;
        prev.next = null;
        curr.next = prev;

        while (post != null) {
            prev = curr;
            curr = post;
            post = post.next;
            curr.next = prev;
        }
        head = curr;
        return head;
    }
}