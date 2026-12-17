class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> al =new PriorityQueue<>(Collections.reverseOrder());
        for(int i: nums)
        {
            al.add(i);
        }
        while(k!=1)
        {
            al.poll();
            k--;
        }
        return al.peek();
    }
}