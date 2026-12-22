class Solution {
    int fun(int []nums , int k)
    {
        int [] count = new int[nums.length+1];
        int i=0 ;
        int d =0 ;
        int m =0 ;
        for(int j=0 ;j<nums.length ;j++)
        {
           if(count[nums[j]]++ ==0)
           {
            d++;
           }
           while(d>k)
           {
            if(--count[nums[i++]]==0)
            d--;
           }
           m = m+j-i+1;

        }
        return m;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return fun(nums,k)-fun(nums,k-1);
    }
}