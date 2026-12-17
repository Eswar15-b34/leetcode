import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] arr = new int[nums.length - k + 1];
        Deque<Integer> al = new ArrayDeque<>();
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (!al.isEmpty() && al.peekFirst() <= i - k) {
                al.pollFirst();
            }
            while (!al.isEmpty() && nums[al.peekLast()] < nums[i]) {
                al.pollLast();
            }
            al.addLast(i);
            if (i >= k - 1) {
                arr[j++] = nums[al.peekFirst()];
            }
        }
        return arr;
    }
}
