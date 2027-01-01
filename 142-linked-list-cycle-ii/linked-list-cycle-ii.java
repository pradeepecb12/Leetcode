/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        Set<ListNode> set=new HashSet<>();
        if(head==null) return null;

        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null){
            if(set.contains(slow) ){
                return slow;
            }
            
            if(set.contains(fast)){
                return fast;
            }
            set.add(slow);
            set.add(fast);
            slow=slow.next;
            fast=fast.next;
        }
        return fast;
        
        
    }
}