class WordDictionary {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
    }

    private final TrieNode root = new TrieNode();

    public void addWord(String word) {
        TrieNode current = root;

        for(int i=0;i<word.length();i++){
            int index = word.charAt(i) - 'a';

            if(current.children[index]==null){
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isWord = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(TrieNode current, String word, int i) {
        if(i == word.length()){
            return current.isWord;
        }

        char ch = word.charAt(i);

        if(ch=='.'){
            for(TrieNode child : current.children) {
                if(child!=null && dfs(child,word,i+1)){
                    return true;
                }
            }
            return false;
        }

        TrieNode child = current.children[ch - 'a'];
        return child!=null && dfs(child, word, i+1);
    }
}
