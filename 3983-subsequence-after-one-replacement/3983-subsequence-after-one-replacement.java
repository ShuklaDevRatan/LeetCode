import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        // Left to Right Matching
        int j = 0;

        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) break;

            left[i] = j;
            j++;
        }

        // Already a subsequence
        if (left[n - 1] != -1) {
            return true;
        }

        // Right to Left Matching
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) break;

            right[i] = j;
            j--;
        }

        // Try replacing each character
        for (int i = 0; i < n; i++) {

            int before = (i == 0) ? -1 : left[i - 1];

            int after = (i == n - 1) ? m : right[i + 1];

            if (i > 0 && before == -1) continue;

            if (i < n - 1 && after == -1) continue;

            if (after - before >= 2) {
                return true;
            }
        }

        return false;
    }
}