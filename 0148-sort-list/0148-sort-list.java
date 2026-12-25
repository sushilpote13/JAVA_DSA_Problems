
class Solution {
    public ListNode sortList(ListNode head) {

        // Base condition
        if (head == null || head.next == null) {
            return head;
        }

        // Step 1: Find middle
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Divide the list
        prev.next = null;

        // Step 3: Sort both halves
        ListNode left = sortList(head);
        ListNode right = sortList(slow);

        // Step 4: Merge sorted halves
        return merge(left, right);
    }

    public ListNode merge(ListNode list1, ListNode list2) {

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } 
            else {
                curr.next = list2;
                list2 = list2.next;
            }

            curr = curr.next;
        }

        // Attach remaining nodes
        if (list1 != null) {
            curr.next = list1;
        }

        if (list2 != null) {
            curr.next = list2;
        }

        return dummy.next;
    }
}
