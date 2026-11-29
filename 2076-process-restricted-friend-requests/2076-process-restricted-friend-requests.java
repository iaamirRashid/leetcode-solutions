class Solution {
    private int[] parent;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // path compression
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // already same group, so already friends
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {
                int px = find(r[0]);
                int py = find(r[1]);

                // merging pu and pv would put x and y in the same group
                if ((px == pu && py == pv) || (px == pv && py == pu)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[pu] = pv; // union
            }
            result[i] = valid;
        }

        return result;
    }
}