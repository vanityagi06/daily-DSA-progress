class Solution {
    public int minDeletion(String s, int k) {
        int[] f = new int[26];
        for (char c : s.toCharArray()) {
            f[c - 'a']++;
        }
        java.util.Arrays.sort(f);
        int d = 0;
        for (int x : f) {
            if (x > 0) d++;
        }
        int ans = 0;
        for (int i = 0; i < 26 && d > k; i++) {
            if (f[i] > 0) {
                ans += f[i];
                d--;
            }
        }
        return ans;
    }
}