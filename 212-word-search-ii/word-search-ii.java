class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();

        for(String word:words) {
            TrieNode current = root;

            for(int i=0;i<word.length();i++){
                int index = word.charAt(i)-'a';

                if(current.children[index]==null) {
                    current.children[index] = new TrieNode();
                }
                current = current.children[index];
            }
            current.word = word;
        }

        List<String> result = new ArrayList<>();

        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                dfs(board,i,j,root,result);
            }
        }
        return result;
    }

    public void dfs(char[][] board, int row, int col, TrieNode current, List<String> result) {
        if(row<0 || row>=board.length || col<0 || col>=board[0].length) return;

        char letter = board[row][col];

        if(letter=='#') return;

        TrieNode next = current.children[letter-'a'];

        if(next==null) return;
        if(next.word!=null) {
            result.add(next.word);
            next.word=null;
        }

        board[row][col]='#';

        dfs(board,row-1,col,next,result);
        dfs(board,row+1,col,next,result);
        dfs(board,row,col-1,next,result);
        dfs(board,row,col+1,next,result);

        board[row][col]=letter;
    }
}
