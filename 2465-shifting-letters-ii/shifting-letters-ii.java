class Solution {
    public String shiftingLetters(String s, int[][] arr1) {
        char[] arr = s.toCharArray();
        int[] arr2 = new int[s.length() + 1];
        String st = "";

        for (int i = 0; i < arr1.length; i++) {
            int sr = arr1[i][0];
            int ed = arr1[i][1];
            int dir = arr1[i][2];

            if (dir == 1) {
                arr2[sr] += 1;
                arr2[ed + 1] -= 1;
            } else {
                arr2[sr] -= 1;
                arr2[ed + 1] += 1;
            }
        }

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr2[i];

            int pos = arr[i] - 'a';
            pos = (pos + sum % 26 + 26) % 26;

            arr[i] = (char) (pos + 'a');
        }

        return new String(arr);
    }
}