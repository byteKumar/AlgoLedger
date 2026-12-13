public class Solution {
    public int black(ArrayList<String> A) {
        int rows = A.size();
        int cols = A.get(0).length();
        boolean[][] visited = new boolean[rows][cols];
        int shapes = 0;
        int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        Queue<int[]> q = new ArrayDeque<>();

        for(int row=0;row<rows;row++){
            for(int col=0;col<cols;col++){
                if(A.get(row).charAt(col)!='X' || visited[row][col]){
                    continue;
                }

                shapes++;
                visited[row][col]=true;
                q.offer(new int[]{row, col});

                while(!q.isEmpty()){
                    int[] node = q.poll();

                    for(int[] dir:directions){
                        int nr = node[0]+dir[0];
                        int nc = node[1]+dir[1];

                        if(nr<0 || nr>=rows || nc<0 || nc>=cols){
                            continue;
                        }

                        if(A.get(nr).charAt(nc)=='X' && !visited[nr][nc]){
                            visited[nr][nc]=true;
                            q.offer(new int[]{nr,nc});
                        }
                    }
                }
            }
        }
        return shapes;
    }
}
