class Solution {
    void swap (int [] arr,int i , int j)
    {
               while(i<j)
               {
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
               }

    }
    public void nextPermutation(int[] arr) {
        int [] a =arr.clone();
        int idx=-1;
        int s=0 ;
        for(int i =arr.length-1 ;i>0 ;i--)
        {
            if(arr[i]>arr[i-1])
            {
                idx=i-1;
                for(int j=arr.length-1 ; j>=0 ;j-- )
        {
            if(arr[j]>arr[idx])
            {
                int temp = arr[j];
                arr[j]=arr[idx];
                arr[idx]=temp;
                break;
            }
        }
        break;
            }
        }
            swap(arr,idx+1,arr.length-1);
    }
}
