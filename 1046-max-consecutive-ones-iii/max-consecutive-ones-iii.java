class Solution {
    public int longestOnes(int[] nums, int k) {
        int mx = 0;
        int i = 0;
        int j=0 ;
        int zero =0 ;
        while (i < nums.length) {
            if(nums[i]==0)
            {
                 zero++;
            }
            while(zero>k)
            {
                if(nums[j]==0)
                    zero--;
                    j++;
            }
            if(zero<=k){
            mx = Math.max(mx, i-j+1);}
            i++;}


        return mx;
    }
}