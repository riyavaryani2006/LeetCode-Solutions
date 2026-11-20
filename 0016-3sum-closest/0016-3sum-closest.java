class Solution {
    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);

        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                // Check if this sum is closer
                if (Math.abs(sum - target) <
                    Math.abs(closestSum - target)) {

                    closestSum = sum;
                }

                // Exact match found
                if (sum == target) {
                    return sum;
                }

                // Move pointers
                else if (sum < target) {
                    left++;
                } 
                else {
                    right--;
                }
            }
        }

        return closestSum;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna