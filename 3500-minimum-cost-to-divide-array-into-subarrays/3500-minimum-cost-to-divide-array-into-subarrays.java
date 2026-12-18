class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[n] = 0;

        long totalCost = prefCost[n];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                long subCost = prefCost[j + 1] - prefCost[i];
                long current = (prefNum[j + 1] + k) * subCost;
                long futureShift = k * (totalCost - prefCost[j + 1]);
                long candidate = current + futureShift + dp[j + 1];
                if (candidate < dp[i]) {
                    dp[i] = candidate;
                }
            }
        }

        return dp[0];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna