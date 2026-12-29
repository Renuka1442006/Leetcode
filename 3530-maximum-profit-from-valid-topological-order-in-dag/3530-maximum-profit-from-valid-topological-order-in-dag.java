
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int totalMasks = 1 << n;

        // Store prerequisites of every node
        int[] prereq = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        // dp[mask] = maximum profit for this processed subset
        long[] dp = new long[totalMasks];

        // Unreachable states
        java.util.Arrays.fill(dp, Long.MIN_VALUE);

        // Initially, no node is processed
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            // Position of the next node (1-based)
            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                // Skip already processed nodes
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & prereq[v]) == prereq[v]) {

                    int newMask = mask | (1 << v);

                    long newProfit =
                        dp[mask] + (long) score[v] * position;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        newProfit
                    );
                }
            }
        }

        return (int) dp[totalMasks - 1];
    }
}
