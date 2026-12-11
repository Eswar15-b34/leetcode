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
        ListNode temp = head;
        int c=1 ;
        while(temp.next!=null)
        {
            c++;
            temp = temp.next;
        }
        int pos = c-n;
        if(pos==0)  {head = head.next; return head;}
        int i=1 ;
        ListNode t = head;
        while(i!=pos)
        {
            t=t.next;
            i++;
        }
        t.next=t.next.next;
        return head;
    } 
}