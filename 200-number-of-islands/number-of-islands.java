class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] visited = new int[m][n];
        int count=0;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(visited[i][j]==0 && grid[i][j]=='1'){
                    count++;
                    bfs(i,j,grid,visited);
                }
            }
        }
        return count;
    }

    public void bfs(int row, int col, char[][] grid, int[][] visited) {
        visited[row][col]=1;
        int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        int m = grid.length;
        int n = grid[0].length;;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{row,col});

        while(!q.isEmpty()){
            int[] node = q.poll();
            int rows = node[0];
            int cols = node[1];

            for(int[] dir:directions) {
                int nr = rows + dir[0];
                int nc = cols + dir[1];

                if(nr<0 || nr>=m || nc<0 || nc>=n) continue;
                if (visited[nr][nc]==0 && grid[nr][nc]=='1'){
                    visited[nr][nc]=1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
    }
}
