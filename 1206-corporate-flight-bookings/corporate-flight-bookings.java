class Solution {
    public int[] corpFlightBookings(int[][] b, int n) {
        int [] arr = new int[n+2];
        for(int i =0 ;i<b.length ;i++)
        {
            arr[b[i][0]]= arr[b[i][0]]+ b[i][2];
            arr[b[i][1]+1]= arr[b[i][1]+1]-b[i][2];
        }
        int sum=0;
        int [] ans = new int[n];
        for(int j=1;j<arr.length-1;j++)
        {
            sum=sum+arr[j];
            ans[j-1]=sum;

        }
        return ans;

    }
}