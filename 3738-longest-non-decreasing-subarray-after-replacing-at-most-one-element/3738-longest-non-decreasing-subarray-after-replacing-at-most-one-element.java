class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // pref[i]: length of longest non-decreasing subarray ending at i
        int[] pref = new int[n];
        pref[0] = 1;
        int maxRun = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
            if (pref[i] > maxRun) {
                maxRun = pref[i];
            }
        }

        // suff[i]: length of longest non-decreasing subarray starting at i
        int[] suff = new int[n];
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
        }

        // Replacing one element can extend a single run by at most 1 (up to n)
        int ans = Math.min(n, maxRun + 1);

        // Try replacing nums[i] to bridge left run [..i-1] and right run [i+1..]
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, pref[i - 1] + suff[i + 1] + 1);
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna