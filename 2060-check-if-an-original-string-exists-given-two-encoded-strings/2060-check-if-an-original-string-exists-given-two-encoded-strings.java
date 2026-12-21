class Solution {
    private int n1, n2;
    private String s1, s2;
    // Offset diff by 1000 so [-999, 999] maps cleanly into [0, 2000]
    private static final int OFFSET = 1000;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.memo = new Boolean[n1 + 1][n2 + 1][2 * OFFSET + 1];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int dIdx = diff + OFFSET;
        if (memo[i][j][dIdx] != null) {
            return memo[i][j][dIdx];
        }

        boolean ans = false;

        // 1. Expand digits in s1 (adds to diff)
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Expand digits in s2 (subtracts from diff)
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. s1 has extra wildcard chars ahead -> s2 must consume a letter
        else if (diff > 0) {
            if (j < n2 && dfs(i, j + 1, diff - 1)) {
                ans = true;
            }
        }
        // 4. s2 has extra wildcard chars ahead -> s1 must consume a letter
        else if (diff < 0) {
            if (i < n1 && dfs(i + 1, j, diff + 1)) {
                ans = true;
            }
        }
        // 5. Aligned on concrete letters
        else {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(i + 1, j + 1, 0);
            }
        }

        return memo[i][j][dIdx] = ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna