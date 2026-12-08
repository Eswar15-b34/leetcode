class Solution {
    public int[][] merge(int[][] it) {
    Arrays.sort(it,(a,b)->(a[0]-b[0]));
    List< int [] > al = new ArrayList<>();
    al.add(it[0]);
    
    for(int i =1 ; i< it.length;i++)
    {
        int [] n= al.get(al.size()-1);
        if(n[1]>=it[i][0])
        {
            n[1]=Math.max(n[1],it[i][1]);
        }
        else
        {
            al.add(it[i]);
        }
    }
    return  al.toArray( new  int [0][]);

    

    }
}