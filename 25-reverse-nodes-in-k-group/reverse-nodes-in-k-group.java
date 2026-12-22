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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(k==1) return head;
        ArrayList<Integer> al = new ArrayList<>();
        ListNode temp = head;
        while(temp!=null)
        {
            al.add(temp.val);
            temp=temp.next;
        }
        for(int i =0 ;i<=al.size()-k;i=i+k)
        {
            int l = i;
            int r=i+k-1;
            while(l<r)
            {
                int t = al.get(l);
                al.set(l,al.get(r));
                al.set(r,t);
                l++;
                r--;
            }
        }
        ListNode ki =head;
        int n=0;
        while(ki!=null)
        {
            ki.val=al.get(n++);
            ki=ki.next;
        }
        return head;
    }
}