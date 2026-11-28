import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            if (item[0] > maxFactor) {
                maxFactor = item[0];
            }
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        int[] factorCount = new int[maxFactor + 1];
        for (int[] item : items) {
            factorCount[item[0]]++;
        }

        int[] gainByFactor = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (factorCount[f] == 0) continue;
            int totalMultiples = 0;
            for (int m = f; m <= maxFactor; m += f) {
                totalMultiples += factorCount[m];
            }
            gainByFactor[f] = Math.max(0, totalMultiples - 1);
        }

        // {price, gain}
        long[][] pairs = new long[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = items[i][1];
            pairs[i][1] = gainByFactor[items[i][0]];
        }

        Arrays.sort(pairs, Comparator.comparingLong(a -> a[0]));

        long remBudget = budget;
        long totalItems = 0;

        for (long[] p : pairs) {
            long price = p[0];
            long gain = p[1];
            if (gain <= 0 || price >= 2 * minPrice) continue;
            if (remBudget < price) break;

            long canBuyBoosted = Math.min(gain, remBudget / price);
            totalItems += canBuyBoosted * 2L;
            remBudget -= canBuyBoosted * price;

            if (canBuyBoosted < gain) {
                break;
            }
        }

        if (remBudget >= minPrice) {
            totalItems += remBudget / minPrice;
        }

        return (int) totalItems;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna