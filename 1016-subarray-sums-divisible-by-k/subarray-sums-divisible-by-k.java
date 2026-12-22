class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer , Integer> hm = new HashMap<>();
        hm.put(0,1);
        int t=0 ;
        int c=0 ;
        for(int  i=0 ;i<nums.length ;i++)
        {
           t = (t + (nums[i] % k + k) % k) % k;
            c=c+hm.getOrDefault(t, 0);
            hm.put(t,hm.getOrDefault(t,0)+1);
        }
        return c;
    }
}