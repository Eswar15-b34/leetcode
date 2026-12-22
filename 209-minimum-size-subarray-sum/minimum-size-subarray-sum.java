class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0 ;
        int sum =0 ;
        int b = Integer.MAX_VALUE;
        for(int j=0 ;j<nums.length ;j++)
        {
            sum = sum + nums[j];
            while(sum >= target)
            {
                b = Math.min(b, j-i+1);
                sum = sum-nums[i++];
            }
        }
        if(b==Integer.MAX_VALUE)
        return 0;
        return b;
    }
}