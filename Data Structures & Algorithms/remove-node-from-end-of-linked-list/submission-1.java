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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null || (head.next==null && n==1)) return null;
        int length=0;
        ListNode temp = head;
        while(temp!=null)
        {
            length++;
            temp=temp.next;
        }
        temp=head;
        int remove = length-n+1;
        int idx=1;
        if(remove == 1)
        {
            head = head.next;
            return head;
        }
        while(temp.next!=null)
        {
            if(idx+1==remove)
            {
                temp.next=temp.next.next;
                break;
            }
            idx+=1;
            temp=temp.next;
        }
        return head;
    }
}
