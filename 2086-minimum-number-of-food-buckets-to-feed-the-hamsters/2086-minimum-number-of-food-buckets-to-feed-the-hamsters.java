class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int lastBucketIndex = -2;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (lastBucketIndex == i - 1) {
                    continue;
                }

                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    lastBucketIndex = i + 1;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                    lastBucketIndex = i - 1;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna