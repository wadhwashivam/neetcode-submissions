class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while(fast != null && fast.next != null){
            fast = fast.next;
            slow = slow.next.next;

            if(slow == fast){
                return true;
            }
        }
        return false;
    }
}
