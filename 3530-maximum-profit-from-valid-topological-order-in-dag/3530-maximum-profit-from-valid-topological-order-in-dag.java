import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, Integer.MIN_VALUE / 2);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            int cur = dp[mask];
            if (cur < 0 && mask != 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                int bit = 1 << v;
                if ((mask & bit) == 0 && (prereq[v] & mask) == prereq[v]) {
                    int nxt = mask | bit;
                    int cand = cur + pos * score[v];
                    if (cand > dp[nxt]) {
                        dp[nxt] = cand;
                    }
                }
            }
        }

        return dp[size - 1];
    }
}