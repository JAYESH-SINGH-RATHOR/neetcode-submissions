class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = -1;
        boolean visited[][] = new boolean[n][m];
        Queue<int[]> q = new LinkedList<>();
        int dr[] = {0, 0, 1, -1};
        int dc[] = {-1, 1, 0, 0};
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!visited[i][j] && grid[i][j] == 1) {
                    visited[i][j] = true;
                    q.add(new int[] {i, j});
                }
            }
        }
         if (q.isEmpty() || q.size() == n * m) {
            return -1; // agar grid me water ya land nhi hai ya q is empty hai to
        }
        while (!q.isEmpty()) {
            int size = q.size();
                count++;
            for (int x = 0; x < size; x++) {
                int curr[] = q.remove();
                int r = curr[0];
                int c = curr[1];
                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m && !visited[nr][nc]) {
                        visited[nr][nc] = true;
                        q.add(new int[] {nr, nc});
                    }
                }
            }
        }
        return count;
    }
}
