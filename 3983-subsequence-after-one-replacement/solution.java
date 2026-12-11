// 19 ms | 47.4 MB
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        Arrays.fill(prefix, m);
        Arrays.fill(suffix, -1);

        int j = 0;
        for (int i = 0; i < m && j < n; i++) {
            if (s.charAt(j) == t.charAt(i)) {
                prefix[j] = i;
                j++;
            }
        }

        if (j == n) {
            return true;
        }

        j = n - 1;
        for (int i = m - 1; i >= 0 && j >= 0; i--) {
            if (s.charAt(j) == t.charAt(i)) {
                suffix[j] = i;
                j--;
            }
        }
        for (int i = 0; i < n; i++) {
            int left = -1;
            int right = m;

            if (i > 0) {
                left = prefix[i - 1];
            }

            if (i < n - 1) {
                right = suffix[i + 1];
            }

            if (right - left > 1) {
                return true;
            }
        }

        return false;
    }
}