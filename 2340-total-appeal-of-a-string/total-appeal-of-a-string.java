// class Solution {
//     public long appealSum(String s) {
//         int[] last = new int[26];
//         long cur = 0, ans = 0;
//         for (int i = 0; i < s.length(); i++) {
//             int c = s.charAt(i) - 'a';
//             cur += i + 1 - last[c];
//             ans += cur;
//             last[c] = i + 1;
//         }
//         return ans;
//     }
// }

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long total = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            total += (long) (i - last[c]) * (n - i);   // substrings where this is the first occurrence
            last[c] = i;
        }
        return total;
    }
}