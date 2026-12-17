class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new LinkedList<>();
        for(int i: tickets)
        {
            q.add(i);
        }
        int i=0;
        while(!q.isEmpty())
        {
            if(k==0)
            {
             i++;
             int val = q.poll();
             if(val==1)
             { 
                return i;
             }
             else 
             {
                val=val-1;
                q.add(val);
                k=q.size()-1;
             }}
             else
             {
                int val = q.poll();
                i++;
                val=val-1;
                if(val==0)
                {
                    k--;
                }
                else
                {
                    q.add(val);
                    k--;
                }
             }
           
        }
        return i;
    }
}