class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode temp = head;
        int count = 0;

        // Step 1: Check whether k nodes are available
        while (count < k) {
            if (temp == null) {
                return head;
            }

            temp = temp.next;
            count++;
        }

        // Step 2: Recursively reverse the remaining groups
        ListNode nextGroup = reverseKGroup(temp, k);

        // Step 3: Reverse the current k nodes
        temp = head;
        ListNode next;

        count = 0;

        while (count < k) {

            next = temp.next;

            temp.next = nextGroup;

            nextGroup = temp;
            temp = next;

            count++;
        }

        return nextGroup;
    }
}