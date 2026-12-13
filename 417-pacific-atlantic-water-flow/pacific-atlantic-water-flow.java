class Solution {
    private int[][] directions = {{-1,0},{1,0},{0,1},{0,-1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        Queue<int[]> pacq = new LinkedList<>();
        Queue<int[]> atlq = new LinkedList<>();
        boolean[][] pac = new boolean[rows][cols];
        boolean[][] atl = new boolean[rows][cols];
        for(int i=0;i<cols;i++) {
            pacq.add(new int[]{0,i});
            atlq.add(new int[]{rows-1,i});
        }
        for(int i=0;i<rows;i++) {
            pacq.add(new int[]{i,0});
            atlq.add(new int[]{i,cols-1});
        }
        bfs(pacq,pac,heights);
        bfs(atlq,atl,heights);
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<rows;i++) {
            for(int j=0;j<cols;j++){
                if(pac[i][j] && atl[i][j]){
                    ans.add(Arrays.asList(i,j));
                }
            }
        }
        return ans;
    }

    public void bfs(Queue<int[]> q, boolean[][] ocean, int[][] heights) {
        while(!q.isEmpty()){
            int[] node = q.poll();
            int r = node[0];
            int c = node[1];
            ocean[r][c]=true;
            for(int[] dir:directions){
                int nr = r + dir[0];
                int nc = c + dir[1];
                if(nr>=0 && nr<heights.length && nc>=0 && nc<heights[0].length && !ocean[nr][nc] && heights[nr][nc]>=heights[r][c]){
                    q.add(new int[]{nr,nc});
                }
            }
        }
    }
}
