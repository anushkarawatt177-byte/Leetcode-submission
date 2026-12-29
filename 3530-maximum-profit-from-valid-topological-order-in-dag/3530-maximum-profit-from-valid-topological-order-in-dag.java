class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] need = new int[n];

        // Store dependencies
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            need[v] |= (1 << u);
        }

        int total = 1 << n;

        // DP array
        int[] dp = new int[total];

        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        // Bitmask DP
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Check if node is already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check dependencies
                if ((mask & need[i]) == need[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
}