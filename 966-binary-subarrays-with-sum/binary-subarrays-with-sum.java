class Solution {
    int atmost(int[] nums , int k)
    {
        if(k<0) return 0;
        int j =0 ;
        int sum =0 ;
        int m =0 ;
        for(int i =0 ;i<nums.length ;i++)
        {
            sum = sum+nums[i];
            while(sum > k )
            {
                sum = sum - nums[j++];
            }
            m = m+i-j+1;
        }
        return m ;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atmost(nums , goal)-atmost(nums,goal-1);
    }
}