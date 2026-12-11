class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // left[i]: earliest index in t available for s[i] after matching s[0..i-1]
        int[] left = new int[n];
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            left[i] = tPtr;
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr == m) {
                // s[0..i] cannot be matched in t
                for (int k = i + 1; k < n; k++) {
                    left[k] = m; // mark impossible for subsequent indices
                }
                break;
            }
            tPtr++; // advance past the matched character for s[i]
        }

        // If all of s was matched in order, s is already a subsequence of t
        if (tPtr <= m && left[n - 1] < m && matchedAllPrefix(s, t)) {
            return true;
        }

        // right[i]: latest index in t available for s[i] before matching s[i+1..n-1]
        int[] right = new int[n];
        int rPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            right[i] = rPtr;
            while (rPtr >= 0 && t.charAt(rPtr) != s.charAt(i)) {
                rPtr--;
            }
            if (rPtr < 0) {
                for (int k = i - 1; k >= 0; k--) {
                    right[k] = -1; // mark impossible for earlier indices
                }
                break;
            }
            rPtr--; // move before the matched character for s[i]
        }

        // Check if replacing s[i] can fit at some valid position in t
        for (int i = 0; i < n; i++) {
            if (left[i] < m && right[i] >= 0 && left[i] <= right[i]) {
                return true;
            }
        }

        return false;
    }

    private boolean matchedAllPrefix(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna