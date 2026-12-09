class Solution {
     public boolean matchReplacements(String s, String sub, char[][] mappings) {
        boolean[][] canBe = new boolean[128][128];

        for (char[] mp : mappings) {
            canBe[mp[0]][mp[1]] = true;
        }

        int n = s.length(), m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                char sc = s.charAt(i + j);
                char tc = sub.charAt(j);

                if (sc != tc && !canBe[tc][sc]) {
                    match = false;
                    break;
                }
            }

            if (match) return true;
        }

        return false;
     }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
     return matchReplacements(s, sub, mappings);   
    }
}