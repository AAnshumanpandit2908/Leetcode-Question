class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;
        int[][] d = {{1 , 0} , {0 ,1} , {-1 , 0} , {0 , -1}};
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(grid[i][j] == '1'){
                    count++;
                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i , j});
                    grid[i][j] = '0';
                    while(!q.isEmpty()){
                        int curr[] = q.poll();
                        int x = curr[0];
                        int y = curr[1];
                        for(int k = 0 ; k < 4 ; k++){
                            int nx = x + d[k][0];
                            int ny = y + d[k][1];
                            if(nx >= 0 && nx < m && ny >= 0 && ny < n && grid[nx][ny] == '1'){
                                grid[nx][ny] = '0';
                                q.offer(new int[]{nx , ny});
                            }
                        }

                    }



                }
                
            }
        }
        return count;

    }
}