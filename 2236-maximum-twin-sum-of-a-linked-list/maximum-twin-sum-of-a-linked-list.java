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
    public int pairSum(ListNode head) {
        ArrayList<Integer> al = new ArrayList<>();
        ListNode t =head;
        while(t!=null) 
        {
            al.add(t.val);
            t=t.next;
        }
        int m=Integer.MIN_VALUE;
        for(int i =0 ;i<al.size()/2;i++)
        {
            int sum = al.get(i)+al.get(al.size()-1-i);
            m = Math.max(sum,m);
        }
        return m;
    }
}