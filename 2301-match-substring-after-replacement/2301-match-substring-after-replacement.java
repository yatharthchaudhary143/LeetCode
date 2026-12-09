class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];

        for (char[] m : mappings) {
            allowed[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int start = 0; start <= n - m; start++) {
            boolean valid = true;

            for (int j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(start + j);

                if (a == b) continue;

                if (!allowed[a][b]) {
                    valid = false;
                    break;
                }
            }

            if (valid) return true;
        }

        return false;
    }
}