class Solution {
      List<List<Integer>> ans = new ArrayList<>();
        void ds(ArrayList<ArrayList<Integer>> adj , int node , boolean [] vis  ,int destination,ArrayList<Integer> al )
        {
             al.add(node);
             if(vis[node]) return ;
            if(node == destination ){ ans.add(new ArrayList<>(al)); }
            vis[node]=true;
            for(int i : adj.get(node))
            {
                   if(!vis[i])
                    ds(adj,i,vis, destination,al);
            }
            al.remove(al.size()-1);
            vis[node]=false;
        }
    public List<List<Integer>> allPathsSourceTarget(int[][] edges) {
        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        ArrayList<Integer> a = new ArrayList<>();
        int source =0;
        int destination = edges.length-1;
        for(int i=0 ; i<edges.length;i++)
        {
            al.add(new ArrayList<>());
        }
        for(int i =0 ; i<edges.length;i++)
        {
                for(int j=0 ;j<edges[i].length ;j++)
                {
                    al.get(i).add(edges[i][j]);
                }
        }
              boolean [] vis = new boolean[al.size()];
              ds(al,source,vis,destination,a ); 
              return ans;

    }
}