class Solution {
    public boolean canFinish(int np, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i =0 ;i<np ;i++)
        {
          adj.add(new ArrayList<>());
        }
        for(int i=0 ;i<pre.length ;i++)
        {
            adj.get(pre[i][1]).add(pre[i][0]);
        }
         ArrayList<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        int [] arr = new int[adj.size()];
        for(int i =0 ;i<adj.size() ;i++)
        {
            for(int j =0 ;j<adj.get(i).size() ;j++)
            {
                arr[(adj.get(i)).get(j)]+=1 ;
            }
       }
       for(int i = 0; i < arr.length; i++)
       {
           if(arr[i] == 0)
           {
               q.add(i);
           }
       }
       while(!q.isEmpty())
       {
           int n = q.remove();
            ans.add(n);
           for(int j=0 ;j<adj.get(n).size();j++)
           {
               int k = adj.get(n).get(j);
               arr[k]--;

               if(arr[k]==0)
               {
                   q.add(k);
               }
           }

       }
       if(ans.size()!=np) return false ; 
       return true;
    }
}