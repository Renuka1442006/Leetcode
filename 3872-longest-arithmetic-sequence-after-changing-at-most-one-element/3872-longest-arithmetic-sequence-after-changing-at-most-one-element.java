class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Calculate left DP
        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {

            if (nums[i] - nums[i-1] ==
                nums[i-1] - nums[i-2]) {

                left[i] = left[i-1] + 1;

            } else {
                left[i] = 2;
            }
        }

        // Step 2: Calculate right DP
        right[n-1] = 1;
        right[n-2] = 2;

        for (int i = n-3; i >= 0; i--) {

            if (nums[i+1] - nums[i] ==
                nums[i+2] - nums[i+1]) {

                right[i] = right[i+1] + 1;

            } else {
                right[i] = 2;
            }
        }

        // Change first or last element
        int ans = Math.max(right[1] + 1, left[n-2] + 1);

        // Step 3: Try changing every middle element
        for (int i = 1; i < n-1; i++) {

            // Case 1: Extend left sequence
            ans = Math.max(ans, left[i-1] + 1);

            // Case 2: Extend right sequence
            ans = Math.max(ans, right[i+1] + 1);

            // Case 3: Connect both sequences
            int diff = nums[i+1] - nums[i-1];

            if (diff % 2 != 0) {
                continue;
            }

            int d = diff / 2;

            int l = 1;
            int r = 1;

            // Check left common difference
            if (i >= 2 &&
                nums[i-1] - nums[i-2] == d) {

                l = left[i-1];
            }

            // Check right common difference
            if (i + 2 < n &&
                nums[i+2] - nums[i+1] == d) {

                r = right[i+1];
            }

            ans = Math.max(ans, l + 1 + r);
        }

        return ans;
    }
}