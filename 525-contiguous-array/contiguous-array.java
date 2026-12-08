class Solution {
    public int findMaxLength(int[] nums) {
      HashMap<Integer,Integer> hm = new HashMap<>();
      hm.put(0,-1);
      int d=0 ;
      int m=0 ;
      for(int i =0 ; i<nums.length ;i++)
      {
         if(nums[i]==1){ d++;}
         else {d--;}

         if(hm.containsKey(d))
         {
            m= Math.max(m, i-hm.get(d));
         }
         else
         {
            hm.put(d,i);
         }
        

      }
      return m;
    }
}