class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int total =0 ;
        int cur = 0 ;
        int cur2 =0;
        for(int i =0 ;i<nums.length;i++)
        {
            cur = Math.max(nums[i], nums[i]+cur);
            max= Math.max(cur , max);
             cur2 = Math.min(nums[i], nums[i]+cur2);
            min= Math.min(cur2 , min);
            total = total+ nums[i];
        }
        System.out.println(max);
        System.out.println(min);
        System.out.println(total);
        if ( (total - min) == 0) return max;
        else return Math.max(max,total-min);
    }
}