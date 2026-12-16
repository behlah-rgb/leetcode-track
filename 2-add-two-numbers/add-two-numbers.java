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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry = 0, sum1 = 0, sum2 = 0;
        ListNode head1 = l1;
        ListNode head2 = l2;
        while (l1 != null && l2 != null) {
            int temp = l1.val + l2.val + carry;
            carry = temp / 10;
            l1.val = temp % 10;
            l2.val = l1.val;
            l1 = l1.next;
            l2 = l2.next;
            sum1++; sum2++;
        }
        while (l1 != null) {
            int temp = l1.val + carry;
            carry = temp / 10;
            l1.val = temp % 10;
            l1 = l1.next;
            sum1++;
        }
        while (l2 != null) {
            int temp = l2.val + carry;
            carry = temp / 10;
            l2.val = temp % 10;
            l2 = l2.next;
            sum2++;
        }

        if (sum1 >= sum2) { 
            if (carry == 1) {
                ListNode curr = head1;
                while (curr.next != null) curr = curr.next;
                ListNode carryNode = new ListNode(1, null); 
                curr.next = carryNode;
            }
            
            return head1;
        }

        if (carry == 1) {
            ListNode curr = head2;
            while (curr.next != null) curr = curr.next;
            ListNode carryNode = new ListNode(1, null); 
            curr.next = carryNode;
        }
        return head2;
    }
}