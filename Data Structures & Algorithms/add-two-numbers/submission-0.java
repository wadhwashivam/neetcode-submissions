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
        ListNode pointer1 = l1;
        
        // now l1 is reversed accessed by prev.
        ListNode prev1 = null;
        while(pointer1 != null){
            ListNode temp = pointer1.next;
            pointer1.next = prev1;
            prev1 = pointer1;
            pointer1 = temp;
        }
        // now accessing the reversed linkedlist.
        int num1 = 0;
        pointer1 = prev1;
        while(pointer1 != null){
            num1 = (num1 * 10) + pointer1.val;
            pointer1 = pointer1.next;
        }
        // now num1 has the reversed linkedlist value as a number


        ListNode pointer2 = l2;
        ListNode prev2 = null;
        while(pointer2 != null){
            ListNode temp = pointer2.next;
            pointer2.next = prev2;
            prev2 = pointer2;
            pointer2 = temp;
        }
        int num2 = 0;
        pointer2 = prev2;
        while(pointer2 != null){
            num2 = (num2 * 10) + pointer2.val;
            pointer2 = pointer2.next;
        }

        int sum = num1+ num2; // sum has 321 + 654 = 975 

        ListNode head = null;
        ListNode tail = null;

        while(sum > 0){
            int digit = sum %10;
            sum = sum/10;

            ListNode newNode = new ListNode(digit);
            if(head == null){
                head = newNode;
                tail = newNode;
            }else{
                newNode.next = head;
                head = newNode;
            }
        }

        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;

    }
}
