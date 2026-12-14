class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (m < 2 || n < 3) {
            return 0;
        }

        int[][] pyr = new int[m][n];
        int[][] inv = new int[m][n];
        int total = 0;

        // Upright pyramids: fill from bottom row up
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    pyr[r][c] = 0;
                } else if (r == m - 1 || c == 0 || c == n - 1) {
                    pyr[r][c] = 1;
                } else {
                    int minChild = Math.min(
                        pyr[r + 1][c],
                        Math.min(pyr[r + 1][c - 1], pyr[r + 1][c + 1])
                    );
                    pyr[r][c] = 1 + minChild;
                }

                if (pyr[r][c] > 1) {
                    total += pyr[r][c] - 1;
                }
            }
        }

        // Inverse pyramids: fill from top row down
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    inv[r][c] = 0;
                } else if (r == 0 || c == 0 || c == n - 1) {
                    inv[r][c] = 1;
                } else {
                    int minChild = Math.min(
                        inv[r - 1][c],
                        Math.min(inv[r - 1][c - 1], inv[r - 1][c + 1])
                    );
                    inv[r][c] = 1 + minChild;
                }

                if (inv[r][c] > 1) {
                    total += inv[r][c] - 1;
                }
            }
        }

        return total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna