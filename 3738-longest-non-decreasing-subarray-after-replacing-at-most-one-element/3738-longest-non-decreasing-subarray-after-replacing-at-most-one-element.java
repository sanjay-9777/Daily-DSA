class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Initialize arrays
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int ans = 1;

        // Step 2: Calculate left array
        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }

            ans = Math.max(ans, left[i]);
        }

        // Step 3: Calculate right array
        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 4: Try replacing each element
        for (int i = 0; i < n; i++) {

            int a = (i - 1 >= 0) ? left[i - 1] : 0;

            int b = (i + 1 < n) ? right[i + 1] : 0;

            // Check whether left and right can connect
            if (i > 0 && i < n - 1 &&
                nums[i - 1] > nums[i + 1]) {

                ans = Math.max(ans, Math.max(a + 1, b + 1));

            } else {

                ans = Math.max(ans, a + b + 1);
            }
        }

        return ans;
    }
}