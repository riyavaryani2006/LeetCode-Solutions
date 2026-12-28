class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ans = 0;
        int cur = 0;
        int i = 0;

        while (i < n) {
            cur += diff[i];
            if (cur > 0) {
                i++;
            } else {
                ans++;
                int placed = Math.min(n - 1, i + 1);
                int coveredEnd = Math.min(n - 1, placed + 1);
                // Advance past [i, coveredEnd] while keeping diff updates intact
                for (int k = i + 1; k <= coveredEnd; k++) {
                    cur += diff[k];
                }
                i = coveredEnd + 1;
            }
        }

        return ans;
    }
}