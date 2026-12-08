class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int count =0 ;
        Arrays.sort(intervals, (a,b)->(a[0]-b[0]));
       int cmp = intervals[0][1];
       for(int i=1 ; i< intervals.length ; i++)
       {
        if(cmp>intervals[i][0])
        {
            count++;
            cmp = Math.min(cmp, intervals[i][1]);
        }
        else 
        {
            cmp = intervals[i][1];
        }
       }
       return count;
    }
}