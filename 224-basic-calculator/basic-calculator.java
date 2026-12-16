
import java.util.*;
class Solution {
    public int calculate(String s) {
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();
        int ans = 0, num = 0, sign = 1;

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if(Character.isDigit(c))
                num = num * 10 + c - '0';

            else if(c == '+' || c == '-') {
                ans += sign * num;
                num = 0;
                if(c == '+') sign = 1;
                else sign = -1;
            }
            else if(c == '(') {
                s1.push(ans);
                s2.push(sign);
                ans = 0;
                sign = 1;
            }
            else if(c == ')') {
                ans += sign * num;
                num = 0;
                ans = s1.pop() + s2.pop() * ans;
            }
        }
        return ans + sign * num;
    }
}
