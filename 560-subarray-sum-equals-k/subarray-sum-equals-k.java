class Solution {
    public int subarraySum(int[] nums, int k) {
       HashMap<Integer, Integer > hm = new HashMap<>();
       hm.put(0,1);
       int t =0 ;
       int c=0 ;
       for(int i =0 ;i<nums.length ;i++)
       {
        t = t+ nums[i];
        c=c+hm.getOrDefault(t-k,0);
        hm.put(t, hm.getOrDefault(t,0)+1);
       }
       return c;
    }
}