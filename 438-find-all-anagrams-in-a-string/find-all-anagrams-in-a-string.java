class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> al = new ArrayList<>();
        if(s.length()<p.length()) return al;
         int [] arr = new int[26];
        int [] arr2 = new int[26];
        for(int i = 0;i<p.length();i++)
        {
            arr2[p.charAt(i)-'a']++;
            arr[s.charAt(i)-'a']++;
        }
        for(int i =0 ; i<s.length()-p.length() ;i++)
        {
             if(Arrays.equals(arr2,arr))
            {
                al.add(i);
            }
            arr[s.charAt(i+(p.length()))-'a'] +=1;
            arr[s.charAt(i)-'a']-=1;
           
        }
         if(Arrays.equals(arr2,arr))
            {
                al.add(s.length()-p.length());
            }

        return al;
    }
}