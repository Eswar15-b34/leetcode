class Solution {
    Queue<String> q = new LinkedList<>();
    void fun(String s ,HashSet<String> wordList, Queue<String> q )
    {
        char [] ch = s.toCharArray();
        for(int i=0 ;i<ch.length ;i++ )
        {
            char o = ch[i];
            for(char j='a' ;j<='z';j++)
            {
                ch[i]=j;
            String st = new String(ch);
             if(wordList.contains(st))
             {
                q.add(st);
                wordList.remove(st);
             }
        }
        ch[i]=o;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> w) {
        if(!w.contains(endWord)) return 0;
        HashSet<String> wordList = new HashSet<>(w);
        q.add(beginWord);
        wordList.remove(beginWord);
        int l=0 ;
        while(!q.isEmpty())
        {
            l++;
            int n = q.size();
            for(int i=0 ;i<n ;i++)
            {
            String cur = q.poll();
            if(cur.equals(endWord)) return l;
             fun(cur,wordList,q);
            } 
        }
        return 0;
    }
}