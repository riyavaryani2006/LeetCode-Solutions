class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            // Check if number already exists
            if (map.containsKey(nums[i])) {

                // Check index difference
                if (i - map.get(nums[i]) <= k) {
                    return true;
                }
            }

            // Store or update the latest index
            map.put(nums[i], i);
        }

        return false;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna