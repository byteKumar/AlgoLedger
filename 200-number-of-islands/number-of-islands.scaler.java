class Pair {
    int first;
    int second;
    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}
public class Solution {
    public void bfs(int ro, int co, ArrayList<ArrayList<Integer>> A, int[][] visited) {
        visited[ro][co]=1;
        Queue<Pair> q = new LinkedList<Pair>();
        q.add(new Pair(ro,co));
        int m = A.size();
        int n = A.get(0).size();

        while(!q.isEmpty()){
            int row = q.peek().first;
            int col = q.peek().second;
            q.remove();

            for(int delrow = -1;delrow<=1;delrow++) {
                for(int delcol = -1; delcol<=1;delcol++) {
                    int nrow = row + delrow;
                    int ncol = col + delcol;
                    if(nrow>=0 && nrow<m && ncol>=0 && ncol<n && visited[nrow][ncol]==0 && A.get(nrow).get(ncol)==1) {
                        visited[nrow][ncol]=1;
                        q.add(new Pair(nrow, ncol));
                    }
                }
            }
        }
    }
    public int solve(ArrayList<ArrayList<Integer>> A) {
        int m = A.size();
        int n = A.get(0).size();

        int[][] visited = new int[m][n];
        int count = 0;
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(visited[i][j]==0 && A.get(i).get(j)==1){
                    count++;
                    bfs(i, j, A, visited);
                }
            }
        }
        return count;
    }
}
