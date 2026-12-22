class Solution {
    int fun(int [] nums , int k)
    {
        int i =0 ;
        int odd =0 ;
        int m =0 ;
        for(int j=0 ;j<nums.length;j++)
        {
            odd +=nums[j]%2;
            while(odd>k)
            {
                odd=odd-nums[i++]%2;
            }
            m =m+j-i+1;
        }
        return m;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return fun(nums,k)-fun(nums,k-1);
    }
}