// class Solution {

//     public int maxProfit(int n, int[][] edges, int[] score) {
//         int[] pre = new int[n];
//         for (int[] e : edges) {
//             pre[e[1]] |= 1 << e[0];
//         }

//         int[] f = new int[1 << n];
//         java.util.Arrays.fill(f, -1);
//         f[0] = 0;
//         for (int s = 0; s < 1 << n; ++s) {
//             if (f[s] == -1) {
//                 continue;
//             }
//             int pos = Integer.bitCount(s) + 1;
//             for (int v = 0; v < n; ++v) {
//                 if (((s >> v) & 1) == 1 || (s & pre[v]) != pre[v]) {
//                     continue;
//                 }
//                 int t = s | (1 << v);
//                 f[t] = Math.max(f[t], f[s] + pos * score[v]);
//             }
//         }
//         return f[(1 << n) - 1];
//     }
// }
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int full = (1 << n) - 1;
        int[] dp = new int[full + 1];

        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) continue;

            int pos = Integer.bitCount(mask) + 1;
            int remaining = full ^ mask;

            while (remaining != 0) {
                int bit = remaining & -remaining;
                remaining ^= bit;

                int i = Integer.numberOfTrailingZeros(bit);

                if ((mask & pre[i]) == pre[i]) {
                    int next = mask | bit;
                    dp[next] = Math.max(dp[next],
                            dp[mask] + score[i] * pos);
                }
            }
        }

        return dp[full];
    }
}