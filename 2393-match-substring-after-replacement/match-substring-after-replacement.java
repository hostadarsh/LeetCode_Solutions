// class Solution {
//     public boolean matchReplacement(String s, String sub, char[][] mappings) {
//         boolean[][] canMap = new boolean[128][128];
//         for (int c = 0; c < 128; ++c) {
//             canMap[c][c] = true;
//         }
//         for (char[] m : mappings) {
//             canMap[m[0]][m[1]] = true;
//         }

//         int n = s.length(), m = sub.length();
//         for (int i = 0; i <= n - m; ++i) {
//             int j = 0;
//             while (j < m && canMap[sub.charAt(j)][s.charAt(i + j)]) {
//                 ++j;
//             }
//             if (j == m) return true;
//         }
//         return false;
//     }
// }

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canMap = new boolean[128][128];
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char from = sub.charAt(j);
                char to = s.charAt(i + j);
                if (from != to && !canMap[from][to]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}