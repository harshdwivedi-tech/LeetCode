// 227 ms | 273.1 MB
class WordDictionary {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEnd = true;
    }

    public boolean search(String word) {
        return findWord(word, 0, root);
    }

    private boolean findWord(String word, int index, TrieNode current) {

        if (index == word.length()) {
            return current.isEnd;
        }

        char ch = word.charAt(index);

        if (ch == '.') {
            for (TrieNode child : current.children) {
                if (child != null) {
                    if (findWord(word, index + 1, child)) {
                        return true;
                    }
                }
            }

            return false;
        }

        int position = ch - 'a';

        if (current.children[position] == null) {
            return false;
        }

        return findWord(word, index + 1, current.children[position]);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */