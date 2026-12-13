public class Solution {
	public void solve(ArrayList<ArrayList<Character>> A) {
        int row = A.size();
        int col = A.get(0).size();
        Queue<int[]> q = new ArrayDeque<>();
        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                boolean onBorder = r==0 || r==row-1 || c==0 || c==col-1;
                if(onBorder && A.get(r).get(c)=='O'){
                    A.get(r).set(c,'S');
                    q.offer(new int[]{r,c});
                }
            }
        }

        int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};

        while(!q.isEmpty()){
            int[] cell = q.poll();

            for(int[] dir:directions) {
                int nr = cell[0]+dir[0];
                int nc = cell[1]+dir[1];

                if(nr<0 || nr>=row || nc<0 || nc>=col) continue;

                if(A.get(nr).get(nc)=='O'){
                    A.get(nr).set(nc,'S');
                    q.offer(new int[]{nr,nc});
                }
            }
        }

        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                char cell = A.get(r).get(c);

                if(cell=='O'){
                    A.get(r).set(c,'X');
                } else if (cell=='S'){
                    A.get(r).set(c,'O');
                }
            }
        }
	}
}
