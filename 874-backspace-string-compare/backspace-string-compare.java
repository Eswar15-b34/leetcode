class Solution {
    String check(String s )
    {
        char [] arr = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        int j=arr.length-1;
        while(j>=0)
        {
            if(arr[j]=='#')
            {
            int i =j;
              while(i>=0)
              {
                if(arr[i]>='a' && arr[i]<='z')
                {
                    arr[i]='.';
                    break;
                }
                i--;
              }
            }
           j--;
        }
        for(char i : arr)
        {
            if(i !='.' && i!='#')
            {
                sb.append(i);
            }
        }
        return sb.toString();
    }
    public boolean backspaceCompare(String s, String t) {
       return check(s).equals(check(t));
    }
}