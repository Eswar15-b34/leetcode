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
    public ListNode deleteMiddle(ListNode head) {
        int c=1 ;
        ListNode t= head;
        while(t.next!=null)
        {
            t=t.next;
            c++;
        }
        if(c==1) return head.next;
        c=c/2;
        ListNode temp =head;
        while(c-1!=0)
        {
            temp=temp.next;
            c--;
        }
        temp.next=temp.next.next;
        return head;
    }
}