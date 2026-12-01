class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(ab, lc);

        long lo = 1;
        long hi = 2_000_000_000L;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long count = countUgly(mid, la, lb, lc, ab, ac, bc, abc);

            if (count >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return (int) lo;
    }

    private long countUgly(long x, long a, long b, long c, long ab, long ac, long bc, long abc) {
        return (x / a) + (x / b) + (x / c)
                - (x / ab) - (x / ac) - (x / bc)
                + (x / abc);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna