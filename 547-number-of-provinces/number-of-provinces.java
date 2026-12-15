class Solution {
       void ds(ArrayList<ArrayList<Integer>> adj , int node , boolean [] vis )
        {
            if(vis[node]==true) return;
            vis[node]=true;
            for(int i : adj.get(node))
            {
                if(vis[i]==false)
                {
                    ds(adj,i,vis);
                }
            }
        }
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i =0 ; i<isConnected.length ;i++)
        {
            ArrayList<Integer> al = new ArrayList<>();
            for(int j=0 ;j<isConnected[i].length;j++)
            {
                if( isConnected[i][j]==1 && i!=j)
                {
                    al.add(j);
                }
            }
            graph.add(al);
           
        }
         System.out.print(graph);
        int c=0 ;
              boolean [] vis = new boolean[graph.size()];
              int count=0;
              for(int i=0 ;i<graph.size() ;i++ )
              {
             if(vis[i]==false)
              {
              count++;
              ds(graph,i,vis);
              }
              }
              return count;
        
    }
}