import java.util.*;

class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] p, int c) {
        Arrays.sort(p);
        Arrays.sort(buses);

        int i=0;
        int j=0;
        int k=c;

        while(i<buses.length) {
            k=c;
            while(j<p.length && p[j]<=buses[i] && k>0) {
                k--;
                j++;
            }
            i++;
        }
        int ans;
        if(k>0) {
            ans=buses[buses.length-1];
        }
        else {
            ans=p[j-1]-1;
        }
        HashSet<Integer> hs=new HashSet<>();
        for(int x:p) {
            hs.add(x);
        }
        while(hs.contains(ans)) {
            ans--;
        }
        return ans;
    }
}