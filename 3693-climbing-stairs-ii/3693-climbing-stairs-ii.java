class Solution {
    public int climbStairs(int n, int[] costs) {
        int[] dp = new int[n + 1];
        // dp[0] = 0 by default
        
        for (int j = 1; j <= n; j++) {
            int minCost = Integer.MAX_VALUE;
            // Try coming from j-1, j-2, or j-3
            for (int i = Math.max(0, j - 3); i < j; i++) {
                int jumpCost = dp[i] + costs[j - 1] + (int) Math.pow(j - i, 2);
                minCost = Math.min(minCost, jumpCost);
            }
            dp[j] = minCost;
        }
        
        return dp[n];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna