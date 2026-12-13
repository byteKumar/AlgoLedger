class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> seen = new HashSet<>();

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char aa=board[i][j];
                if(aa!='.'){
                    if(!seen.add(aa + " at " + i) || !seen.add(aa + " at col  " + j) || !seen.add(aa + " at box " + i/3 + "-" + j/3)){
                        return false;
                    }
                }
            }
        } 
        return true;
    }
}
