public class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }

        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            // Start of a new block of size k
            if (i % k == 0) {
                left[i] = nums[i];
            } else {
                left[i] = Math.max(left[i - 1], nums[i]);
            }

            int rIdx = n - 1 - i;
            // End of a block (from the right)
            if (rIdx % k == k - 1 || rIdx == n - 1) {
                right[rIdx] = nums[rIdx];
            } else {
                right[rIdx] = Math.max(right[rIdx + 1], nums[rIdx]);
            }
        }

        int[] result = new int[n - k + 1];
        for (int i = 0; i <= n - k; i++) {
            result[i] = Math.max(right[i], left[i + k - 1]);
        }

        return result;
    }
}