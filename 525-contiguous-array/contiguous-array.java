class Solution {
    public int findMaxLength(int[] nums) {
        int m = 0;
        for(int i =0 ; i< nums.length ;i++)
        {
            if(nums[i]==0) nums[i]=-1;
        }
        HashMap<Integer , Integer> hs = new HashMap<>();
        hs.put(0,-1);
        int sum=0;
        for(int i=0 ;i<nums.length;i++)
        {
            sum = sum+nums[i];
            if(hs.containsKey(sum))
            {
                 m = Math.max(m, i-hs.get(sum));
            }
            else
            {
                hs.put(sum,i);
            }
        }
        return m;
    }
}