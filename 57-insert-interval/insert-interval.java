class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        Arrays.sort(intervals , (a,b)->(a[0]-b[0]));
        List<int []> al = new ArrayList<>();
        int i=0;
        int j =0 ;
        while(i<intervals.length && intervals[i][1] < newInterval[0] )
         {
            al.add(intervals[i]);
            i++;
         }
         while(i<intervals.length && intervals[i][0]<=newInterval[1])
         {
           newInterval[0]= Math.min(newInterval[0],intervals[i][0]);
           newInterval[1]= Math.max(newInterval[1],intervals[i][1]);
           i++;
         }
         al.add(newInterval);
         for(int k = i; k< intervals.length ;k++)
         {
            al.add(intervals[k]);
         }
         return al.toArray(new int[0][]);
    }
}