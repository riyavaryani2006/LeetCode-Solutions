class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] bonus = new int[n];

        for (int i = 0; i < n; i++) {
            int fi = items[i][0];
            int cnt = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % fi == 0) {
                    cnt++;
                }
            }
            bonus[i] = cnt;
        }

        int[] dp = new int[budget + 1];
        int NEG_INF = Integer.MIN_VALUE / 4;

        for (int i = 0; i < n; i++) {
            int price = items[i][1];
            if (price > budget) {
                continue;
            }

            int[] boughtOnce = new int[budget + 1];
            int[] extra = new int[budget + 1];
            for (int b = 0; b <= budget; b++) {
                boughtOnce[b] = NEG_INF;
                extra[b] = NEG_INF;
            }

            for (int b = price; b <= budget; b++) {
                boughtOnce[b] = dp[b - price] + 1 + bonus[i];
                extra[b] = boughtOnce[b];
            }

            for (int b = price; b <= budget; b++) {
                if (extra[b - price] != NEG_INF) {
                    extra[b] = Math.max(extra[b], extra[b - price] + 1);
                }
            }

            for (int b = price; b <= budget; b++) {
                dp[b] = Math.max(dp[b], extra[b]);
            }
        }

        int ans = 0;
        for (int b = 0; b <= budget; b++) {
            ans = Math.max(ans, dp[b]);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna