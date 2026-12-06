class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int ans = 0;

        boolean[][] vis = new boolean[n][m];

        // Queue stores {row, column, time}
        Queue<int[]> q = new LinkedList<>();

        // Count fresh oranges
        int fresh = 0;

        // Push all rotten oranges into queue
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j, 0});
                    vis[i][j] = true;
                }

                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        // BFS
        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int i = curr[0];
            int j = curr[1];
            int time = curr[2];

            ans = Math.max(ans, time);

            // TOP
            if (i - 1 >= 0 && !vis[i - 1][j] && grid[i - 1][j] == 1) {
                q.add(new int[]{i - 1, j, time + 1});
                vis[i - 1][j] = true;
                fresh--;
            }

            // RIGHT
            if (j + 1 < m && !vis[i][j + 1] && grid[i][j + 1] == 1) {
                q.add(new int[]{i, j + 1, time + 1});
                vis[i][j + 1] = true;
                fresh--;
            }

            // BOTTOM
            if (i + 1 < n && !vis[i + 1][j] && grid[i + 1][j] == 1) {
                q.add(new int[]{i + 1, j, time + 1});
                vis[i + 1][j] = true;
                fresh--;
            }

            // LEFT
            if (j - 1 >= 0 && !vis[i][j - 1] && grid[i][j - 1] == 1) {
                q.add(new int[]{i, j - 1, time + 1});
                vis[i][j - 1] = true;
                fresh--;
            }
        }

        // If fresh oranges remain, some cannot rot
        if (fresh > 0) {
            return -1;
        }

        return ans;
    }
}