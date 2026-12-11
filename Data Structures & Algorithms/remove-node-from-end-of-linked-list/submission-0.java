class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);   // handles removing the head
        ListNode fast = dummy;
        ListNode slow = dummy;

        for (int i = 0; i <= n; i++) {            // move fast n + 1 steps ahead
            fast = fast.next;
        }
        while (fast != null) {                    // move both until fast falls off
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;               // skip the target node
        return dummy.next;
    }
}