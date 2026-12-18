class Solution {
    public boolean canJump(int[] nums) {
        int n=0;
        for(int i=0 ;i<nums.length ;i++)
        {
            if(n<i) return false;
            n= Math.max(n,nums[i]+i);
        }
        return true;
    }
}