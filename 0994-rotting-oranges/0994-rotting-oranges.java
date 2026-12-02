class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> Q = new LinkedList<>();
        int fresh = 0;
        int[][] d = { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 }};
        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                if (grid[i][j] == 2){
                    Q.offer(new int[] { i, j });
                } else if (grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        int level = 0;
        while (!Q.isEmpty() && fresh > 0){
            int size = Q.size();
            for (int i = 0; i < size; i++){
                int[] curr = Q.poll();
                int x = curr[0];
                int y = curr[1];
                for (int k = 0; k < 4; k++){
                    int nx = x + d[k][0];
                    int ny = y + d[k][1];
                    if (nx >= 0 && nx < m && ny >= 0 && ny < n && grid[nx][ny] == 1){
                        grid[nx][ny] = 2;
                        fresh--;
                        Q.offer(new int[] { nx, ny });
                    }
                }
            }
            level++;
        }
    
        return fresh == 0 ? level : -1;
    }
}