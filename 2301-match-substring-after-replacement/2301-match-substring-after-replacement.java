class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store all valid mappings
        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible starting position
        for (int i = 0; i <= n - m; i++) {

            boolean matched = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                // Characters are different and replacement is not allowed
                if (a != b && !map[a][b]) {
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