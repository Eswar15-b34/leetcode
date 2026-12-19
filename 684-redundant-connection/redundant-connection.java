class Solution {
    int parent[];
    int ans [] = {0,0};
    public int find(int x) {
        if(x==parent[x])
        return x;
        return find(parent[x]);
    }
    public void unionSet(int x, int y) {
        int rootx=find(x);
        int rooty= find(y);
        if(rootx!=rooty)
        parent[rooty]=rootx;
        else
        {
            ans[0]=x;
            ans[1]=y;
            return;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        parent = new int[edges.length+1];
        for(int i=0 ;i<parent.length ;i++)
        {
            parent[i]=i;
        }
        for(int [] arr : edges )
        {
            unionSet(arr[0],arr[1]);
        }
        return ans;
    }
}