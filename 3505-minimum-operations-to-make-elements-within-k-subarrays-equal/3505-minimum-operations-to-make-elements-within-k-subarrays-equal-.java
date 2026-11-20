import java.util.*;

class Solution {
    private int leftSize = 0, rightSize = 0;
    private long leftSum = 0, rightSum = 0;
    
    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        long[] windowCost = new long[n];
        Arrays.fill(windowCost, Long.MAX_VALUE / 4);
        
        TreeMap<Long, Integer> left = new TreeMap<>();
        TreeMap<Long, Integer> right = new TreeMap<>();
        leftSize = 0; rightSize = 0;
        leftSum = 0; rightSum = 0;
        
        for (int i = 0; i < n; i++) {
            long val = nums[i];
            if (left.isEmpty() || val <= left.lastKey()) {
                left.put(val, left.getOrDefault(val, 0) + 1);
                leftSum += val;
                leftSize++;
            } else {
                right.put(val, right.getOrDefault(val, 0) + 1);
                rightSum += val;
                rightSize++;
            }
            balance(left, right, x);
            
            if (i >= x) {
                long outVal = nums[i - x];
                if (left.containsKey(outVal)) {
                    remove(left, outVal);
                    leftSum -= outVal;
                    leftSize--;
                } else {
                    remove(right, outVal);
                    rightSum -= outVal;
                    rightSize--;
                }
                balance(left, right, x);
            }
            
            if (i >= x - 1) {
                long median = left.lastKey();
                windowCost[i] = (rightSum - rightSize * median) + (leftSize * median - leftSum);
            }
        }
        
        // DP: dp[j][i] = min cost using j windows up to index i
        long[][] dp = new long[k + 1][n + 1];
        for (int j = 0; j <= k; j++) {
            Arrays.fill(dp[j], Long.MAX_VALUE / 4);
        }
        dp[0][0] = 0;
        for (int i = 0; i <= n; i++) {
            dp[0][i] = 0;
        }
        
        for (int j = 1; j <= k; j++) {
            long minPrev = Long.MAX_VALUE / 4;
            for (int i = 1; i <= n; i++) {
                // If we can place a window ending at i - 1
                if (i >= x) {
                    minPrev = Math.min(minPrev, dp[j - 1][i - x]);
                }
                
                dp[j][i] = dp[j][i - 1]; // Option 1: Do not end a window at i - 1
                if (i >= x) {
                    long cost = windowCost[i - 1];
                    if (minPrev < Long.MAX_VALUE / 4 && cost < Long.MAX_VALUE / 4) {
                        dp[j][i] = Math.min(dp[j][i], minPrev + cost); // Option 2: End a window at i - 1
                    }
                }
            }
        }
        
        return dp[k][n];
    }
    
    private void balance(TreeMap<Long, Integer> left, TreeMap<Long, Integer> right, int x) {
        while (leftSize > (x + 1) / 2 && !left.isEmpty()) {
            long maxVal = left.lastKey();
            remove(left, maxVal);
            leftSum -= maxVal;
            leftSize--;
            
            right.put(maxVal, right.getOrDefault(maxVal, 0) + 1);
            rightSum += maxVal;
            rightSize++;
        }
        while (leftSize < (x + 1) / 2 && !right.isEmpty()) {
            long minVal = right.firstKey();
            remove(right, minVal);
            rightSum -= minVal;
            rightSize--;
            
            left.put(minVal, left.getOrDefault(minVal, 0) + 1);
            leftSum += minVal;
            leftSize++;
        }
    }
    
    private void remove(TreeMap<Long, Integer> map, long val) {
        Integer count = map.get(val);
        if (count == null) return;
        if (count == 1) {
            map.remove(val);
        } else {
            map.put(val, count - 1);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna