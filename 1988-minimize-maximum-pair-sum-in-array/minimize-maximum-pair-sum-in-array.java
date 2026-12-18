class Solution {
    public int minPairSum(int[] nums) {
        int max=Integer.MIN_VALUE;
        Arrays.sort(nums);
        int i=0 ;
        int j=nums.length-1;
        while(i<j)
        {
            max=Math.max(max,nums[i++]+nums[j--]);

        }
        return max;
    }
}