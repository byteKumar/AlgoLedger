class PrefixTree {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
    }

    private final TrieNode root;

    public PrefixTree() {
        root = new TrieNode();
    }

    public void insert(String word) {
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
        TrieNode node = findNode(word);
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private TrieNode findNode(String text) {
        TrieNode current = root;

        for(int i=0;i<text.length();i++){
            int index = text.charAt(i)-'a';
            current = current.children[index];

            if(current == null) {
                return null;
            }
        }
        return current;
    }
}
