class Solution {
    public int maxProduct(int[] nums) {
       int  p =1 ;
       int  k = Integer.MIN_VALUE;
      for(int i=0 ;i<nums.length ;i++)
      {
        p = p*nums[i];
        
        System.out.print(p + " ");
        k= Math.max(p,k);
        if(p==0) p=1;
      }
      System.out.println(k);
      System.out.println();
      p=1;
      for(int j = nums.length-1 ; j>0 ;j--)
      {
        p=p*nums[j];
      
         System.out.print(p + " ");
        k=Math.max(p,k);
          if(p==0) p=1;
      }
      System.out.println(k);

      return k;
    }
}