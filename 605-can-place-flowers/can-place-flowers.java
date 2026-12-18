class Solution {
    public boolean canPlaceFlowers(int[] arr, int n) {
       if(arr.length==1) 
       {
         if((arr[0]==1 && n==0)|| (arr[0]==0 && ( n==1 || n==0)) ) return true;
         return false;
       }
        for(int i=0 ;i<=arr.length-1 ;i++)
        {
            if(i==0)
            {
               if(arr[i+1]==0 && arr[i]==0)
            {
                n--;
                arr[i]=1;
            } 
            }
            else if(i==arr.length-1)
            {
               if(arr[i-1]==0 && arr[i]==0)
            {
                n--;
                arr[i]=1;
            } 
            }
            else if(arr[i-1]==0 && arr[i+1]==0 && arr[i]==0)
            {
                n--;
                arr[i]=1;
            }
        
        }
        return n<=0;
    }
}