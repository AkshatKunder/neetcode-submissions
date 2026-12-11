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
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode mid = slow;
        ListNode prev = null;
        ListNode curr = mid.next;
        mid.next = null;
        while(curr!=null)
        {
            ListNode after = curr.next;
            curr.next = prev;
            prev = curr;
            curr = after;
        }
        ListNode left = head;
        ListNode right = prev;
        ListNode nextl , nextr;
        while(left!=null && right!=null)
        {
            nextl = left.next;
            left.next = right;
            nextr = right.next;
            right.next = nextl;
            left = nextl;
            right = nextr;
        }        
        
    }
}
