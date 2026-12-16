class Solution {
      boolean k =false;
        void ds(ArrayList<ArrayList<Integer>> adj , int node , boolean [] vis  ,int destination )
        {
            if(k) return ;
            if(node == destination ){ k= true; return;}
            vis[node]=true;
            for(int i : adj.get(node))
            {
                if(vis[i]==false)
                {
                    ds(adj,i,vis, destination);
                }
            }
        }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        for(int i=0 ; i<n;i++)
        {
            al.add(new ArrayList<>());
        }
        for(int i =0 ; i<edges.length;i++)
        {
                 
                al.get(edges[i][0]).add(edges[i][1]);
                al.get(edges[i][1]).add(edges[i][0]);
        }
              boolean [] vis = new boolean[al.size()];
              ds(al,source,vis,destination );
              return k;

    }
}