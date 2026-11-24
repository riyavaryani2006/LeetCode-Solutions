class Solution {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int ans = 1;

        for (int i = 0; i < n; i++) {
            long prod = 1;
            long lcm = 1;
            int gcd = 0;
            long maxPossibleRhs = 2520L * nums[i];

            for (int j = i; j < n; j++) {
                int val = nums[j];
                gcd = (j == i) ? val : gcd(gcd, val);
                lcm = lcm(lcm, val);

                if (prod > maxPossibleRhs / val) {
                    break;
                }
                prod *= val;

                if (prod == lcm * (long) gcd) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }

        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }

    private long gcdLong(long a, long b) {
        while (b != 0) {
            long tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcdLong(a, b)) * b;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna