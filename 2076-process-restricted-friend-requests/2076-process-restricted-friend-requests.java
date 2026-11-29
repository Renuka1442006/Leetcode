class Solution {

    int[] parent;

    int find(int x) {
        if (parent[x] == x)
            return x;

        return parent[x] = find(parent[x]);
    }

    void union(int x, int y) {
        int rx = find(x);
        int ry = find(y);

        if (rx != ry) {
            parent[ry] = rx;
        }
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

            int ru = find(u);
            int rv = find(v);

            // Already in the same group
            if (ru == rv) {
                result[i] = true;
                continue;
            }

            boolean conflict = false;

            // Check all restrictions
            for (int[] r : restrictions) {

                int x = r[0];
                int y = r[1];

                int rx = find(x);
                int ry = find(y);

                if ((rx == ru && ry == rv) ||
                    (rx == rv && ry == ru)) {

                    conflict = true;
                    break;
                }
            }

            // Reject if restriction is violated
            if (conflict) {
                result[i] = false;
            } 
            else {
                union(u, v);
                result[i] = true;
            }
        }

        return result;
    }
}