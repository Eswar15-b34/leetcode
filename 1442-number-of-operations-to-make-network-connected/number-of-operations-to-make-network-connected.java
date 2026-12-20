class Solution {
    int parent[];

    public int find(int x) {
        if(parent[x]==x) {
            return x;
        }
        return parent[x]=find(parent[x]);
    }

    public int makeConnected(int n, int[][] connections) {
        parent=new int[n];
        int k=0;

        for(int i=0;i<n;i++) {
            parent[i]=i;
        }

        for(int i=0;i<connections.length;i++) {
            int x=connections[i][0];
            int y=connections[i][1];

            if(find(x)!=find(y)) {
                parent[find(x)]=find(y);
            }
            else {
                k++;
            }
        }

        int count=0;
        for(int i=0;i<parent.length;i++) {
            if(parent[i]==i) {
                count++;
            }
        }

        if(k>=count-1) return count-1;
        return -1;
    }
}