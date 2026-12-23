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
        if(head == null){
            return null;
        }

        int n = 0;
        ListNode temp = head;
        // Calculate the Size
        while(temp != null){
            n++;
            temp = temp.next;
        }

        // Drop it into Arrays
        int[] arr = new int[n];
        temp = head;
        for(int i = 0; i < n; i++){
            arr[i] = temp.val;
            temp = temp.next;
        }

        // Reverse the Array
        int left = 0;
        int right = n-1;
        while(left < right){
            int t = arr[left];
            arr[left] = arr[right];
            arr[right] = t;

            left++;
            right--;
        }

        // Put the reversed one in new ListNode
        temp = head;
        for(int i = 0; i < n; i++){
            temp.val = arr[i];
            temp = temp.next;
        }

        return head;
    }
}
