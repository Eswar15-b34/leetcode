class Solution {
    public int findMinArrowShots(int[][] points) {
        ArrayList<int []  > al = new ArrayList<>();
        Arrays.sort(points , (a,b)-> Integer.compare(a[0],b[0]));
        Arrays.sort(points , (a,b)-> Integer.compare(a[1],b[1]));
        for(int i =0 ;i<points.length ;i++)
        {
            for(int j=0 ; j<points[i].length ; j++)
            {
                System.out.print(points[i][j]+ " ");
            }
            System.out.println();
        }
        al.add(points[0]);
        for(int i=1 ;i<points.length;i++)
        {
            int [] n = al.get(al.size()-1);
            if(n[1]>=points[i][0] )
            {
                n[0]=points[i][0];
            }
            else
            {
                al.add(points[i]);
            }
        }
        return al.size();
        
    }
}