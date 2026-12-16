class Solution {
    public boolean isBipartite(int[][] graph) {
       int [] arr = new int[graph.length];
       for(int i =0 ;i<graph.length ;i++)
       {
         if(arr[i]!=0) continue;
         Queue<Integer> q = new LinkedList<>();
         q.add(i);
         arr[i]=1;
         while(!q.isEmpty())
         {
            int cur = q.poll();
            for(int k : graph[cur])
            {
                if(arr[k]==0)
                {
                    arr[k]=-arr[cur];
                    q.add(k);
                }
                else if(arr[k]==arr[cur]) return false;
            }
         }
       }
       return true;
    }
}