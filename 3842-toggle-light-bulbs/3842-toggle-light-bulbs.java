import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];

        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna