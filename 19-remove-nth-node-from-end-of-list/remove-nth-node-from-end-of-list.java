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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int length = 0;
        ListNode count = head;
        while (count != null) {
            count = count.next; 
            length++;
        }
        int k = length - n + 1;
        if (k == 1) {
            head = head.next;
            return head;
        }
        ListNode curr = head;
        while (curr.next != null && k != 2) {
            k--; curr = curr.next;
        }
        curr.next = curr.next.next;

        return head;
    }
}