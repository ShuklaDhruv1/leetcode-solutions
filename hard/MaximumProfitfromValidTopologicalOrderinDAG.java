import java.util.*;

class MaximumProfitfromValidTopologicalOrderinDAG {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int size = 1 << n;

        // prerequisites[i] contains all nodes that must come before i
        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        long[] dp = new long[size];
        Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            // Next position is number of processed nodes + 1
            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {

                // Skip already processed nodes
                if ((mask & (1 << node)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((prerequisites[node] & mask) != prerequisites[node]) {
                    continue;
                }

                int newMask = mask | (1 << node);

                long profit = dp[mask] +
                        (long) score[node] * position;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return (int) dp[size - 1];
    }
}
