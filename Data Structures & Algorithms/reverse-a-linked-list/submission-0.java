class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null) {
            return null;
        }
        // Step 1: Calculate the linked list size
        int n = 0;
        ListNode temp = head;
        while (temp != null) {
            n++;
            temp = temp.next;
        }
        // Step 2: Store node values in an array
        int[] arr = new int[n];
        temp = head;
        for (int i = 0; i < n; i++) {
            arr[i] = temp.val;
            temp = temp.next;
        }
        // Step 3: Reverse the array
        int left = 0;
        int right = n - 1;
        while (left < right) {
            int t = arr[left];
            arr[left] = arr[right];
            arr[right] = t;

            left++;
            right--;
        }
        // Step 4: Write reversed values back into linked list
        temp = head;
        for (int i = 0; i < n; i++) {
            temp.val = arr[i];
            temp = temp.next;
        }

        return head;
    }
}