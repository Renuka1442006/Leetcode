class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        int ans = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            // Already covered by an additional bulb
            if (i <= extraRight) {
                continue;
            }

            // Covered by an existing bulb
            if (active > 0) {
                continue;
            }

            // Install a new bulb at i + 1, if possible
            ans++;

            extraRight = Math.min(n - 1, i + 2);
        }

        return ans;
    }
}