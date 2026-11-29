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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null) return list2;
        else if(list2 == null) return list1;
        ListNode t1 = list1;
        ListNode t2 = list2;
        ListNode dummy = new ListNode(-1);
        ListNode head = dummy;
        while(t1!=null && t2!=null)
        {
            if(t1.val == t2.val)
            {
                ListNode next1 = t1.next;
                ListNode next2 = t2.next;
                dummy.next=t1;
                dummy.next.next=t2;
                dummy=dummy.next.next;
                t1=next1;
                t2=next2;
            }else if(t1.val < t2.val)
            {
                dummy.next = t1;
                dummy = dummy.next;
                t1=t1.next;
            }else{
                dummy.next = t2;
                dummy=dummy.next;
                t2=t2.next;
            }
        } 
        if(t1==null)
        {
            while(t2!=null)
            {
                dummy.next=t2;
                t2=t2.next;
                dummy=dummy.next;
            }
        }
        if(t2==null)
        {
            while(t1!=null)
            {
                dummy.next=t1;
                t1=t1.next;
                dummy=dummy.next;
            }
        }
        return head.next;
    }
}