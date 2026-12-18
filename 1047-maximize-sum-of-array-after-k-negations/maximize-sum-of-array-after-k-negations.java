class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int i = 0;
        while (k > 0) {
            if (i >= nums.length) {
                i = nums.length - 1;
            }
            if (nums[i] < 0) {
                nums[i] = -nums[i];
                k--;
                i++;
            } else if (nums[i] == 0) {
                break;
            } else if (k % 2 != 0) {
                if (i > 0 && nums[i - 1] < nums[i]) {
                    i--;
                }
                nums[i] = -nums[i];
                break;
            } else {
                break;
            }
        }
        int s = 0;
        for (int l : nums) {
            s = s + l;
        }
        return s;
    }
}
