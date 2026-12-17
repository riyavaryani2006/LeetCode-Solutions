class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] leftDiff = new int[n];
        int[] right = new int[n];
        int[] rightDiff = new int[n];

        left[0] = 1;
        int bestRun = 1;
        for (int i = 1; i < n; i++) {
            int d = nums[i] - nums[i - 1];
            leftDiff[i] = d;
            if (i >= 2 && leftDiff[i - 1] == d) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            bestRun = Math.max(bestRun, left[i]);
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];
            rightDiff[i] = d;
            if (i + 2 < n && rightDiff[i + 1] == d) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            bestRun = Math.max(bestRun, right[i]);
        }

        int ans = Math.min(n, bestRun + 1);

        for (int i = 1; i <= n - 2; i++) {
            // Extend left or right arithmetic subarray by replacing nums[i]
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            // Bridge left and right across index i if common difference is an integer
            int diffSpan = nums[i + 1] - nums[i - 1];
            if (diffSpan % 2 == 0) {
                int d = diffSpan / 2;
                int lLen = (i - 1 >= 1 && leftDiff[i - 1] == d) ? left[i - 1] : 1;
                int rLen = (i + 1 <= n - 2 && rightDiff[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, lLen + 1 + rLen);
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna