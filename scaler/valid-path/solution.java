public class Solution {
    public String solve(int A, int B, int C, int D, ArrayList<Integer> E, ArrayList<Integer> F) {
        boolean[][] blocked = new boolean[A+1][B+1];
        for(int x=0;x<=A;x++) {
            for(int y=0;y<=B;y++) {
                for(int i=0;i<C;i++) {
                    int dx = x - E.get(i);
                    int dy = y - F.get(i);
                    if(dx*dx+dy*dy<=D*D) {
                        blocked[x][y]=true;
                    }
                }
            }
        }
        if(blocked[0][0] || blocked[A][B]) return "NO";
        boolean[][] visited = new boolean[A+1][B+1];
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{0,0});
        visited[0][0]=true;
        while(!q.isEmpty()){
            int[] poll = q.poll();
            int x = poll[0];
            int y = poll[1];

            if(x==A && y==B) return "YES";

            for(int dx=-1;dx<=1;dx++){
                for(int dy=-1;dy<=1;dy++){
                    if(dx==0 && dy==0) continue;
                    int nx = x+dx;
                    int ny = y+dy;

                    if(nx<0 || nx>A || ny<0 || ny>B) continue;
                    if(visited[nx][ny] || blocked[nx][ny]) continue;

                    visited[nx][ny] = true;
                    q.offer(new int[]{nx,ny});
                }
            }
        }
        return "NO";
    }
}
