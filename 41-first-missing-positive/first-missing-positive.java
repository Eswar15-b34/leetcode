class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        int m = Integer.MIN_VALUE;
        for( int i =0 ; i<nums.length ;i++)
        {
            hs.add(nums[i]);
            m= Math.max(nums[i],m);
        }
        if(m<0) return 1;
        for(int i =1 ; i<= m;i++)
        {
            if(!hs.contains(i))
            {
                return i ;
            }
        }
        return m+1;

    }
}