class Solution {
    public int maxAbsoluteSum(int[] nums) {
         int c = 0;
         int c1 =0;
        int m1=Integer.MIN_VALUE;
        int m2 = Integer.MAX_VALUE;
        for(int i=0 ;i<nums.length ;i++)
        {
           
           c = Math.max(nums[i], nums[i]+c);
           m1=Math.max(m1,c);
           c1 = Math.min(nums[i], nums[i]+c1);
           m2 = Math.min(m2,c1);

        }
        return Math.max(m1, -m2);
        
        
    }
}