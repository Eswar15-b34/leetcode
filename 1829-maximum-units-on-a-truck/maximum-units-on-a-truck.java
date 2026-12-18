class Solution {
    public int maximumUnits(int[][] boxTypes, int t) {
        int sum=0;
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
        for(int i=0 ;i<boxTypes.length ;i++)
        {
            int k=t;
               t=t-boxTypes[i][0];
                if(t>0)
                {
                    sum=sum+(boxTypes[i][0]*boxTypes[i][1]);
                }
                else
                {
                   sum=sum+(k*boxTypes[i][1]);
                   break;
                }
        }
        return sum;
    }
}