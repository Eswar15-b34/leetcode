class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int i = 0, max = 0, b = 0;
        for (int j = 0; j < s.length(); j++) {
            freq[s.charAt(j) - 'A']++;
            max = Math.max(max, freq[s.charAt(j) - 'A']);
            while ((j - i + 1) - max > k) {
                freq[s.charAt(i) - 'A']--;
                i++;
            }
            b = Math.max(b, j - i + 1);
        }
        return b;
    }
}