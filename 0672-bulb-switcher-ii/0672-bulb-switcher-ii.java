class Solution {
    public int flipLights(int n, int presses) {

        Set<String> set = new HashSet<>();

        // Only the first three bulbs are required
        n = Math.min(n, 3);

        // Generate all 16 button combinations
        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            // Check whether this combination is possible
            if (count > presses ||
                (presses - count) % 2 != 0) {
                continue;
            }

            StringBuilder sb = new StringBuilder();

            for (int i = 1; i <= n; i++) {

                // Initially every bulb is ON
                int bulb = 1;

                // Button 1
                if ((mask & 1) != 0) {
                    bulb ^= 1;
                }

                // Button 2
                if ((mask & 2) != 0 && i % 2 == 0) {
                    bulb ^= 1;
                }

                // Button 3
                if ((mask & 4) != 0 && i % 2 != 0) {
                    bulb ^= 1;
                }

                // Button 4
                if ((mask & 8) != 0 && i % 3 == 1) {
                    bulb ^= 1;
                }

                sb.append(bulb);
            }

            set.add(sb.toString());
        }

        return set.size();
    }
}