class Solution {
    public int maxSubArray(int[] nums) {
        int c = 0;
        int max=Integer.MIN_VALUE;
        for(int i=0 ;i<nums.length ;i++)
        {
           c = Math.max(nums[i], nums[i]+c);
           max=Math.max(max,c);
        }
        
        return max;
    }
}