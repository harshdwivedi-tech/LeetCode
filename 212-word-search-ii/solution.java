// 152 ms | 46.8 MB
class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    public List<String> findWords(char[][] board, String[] words) {

        List<String> result = new ArrayList<>();
        TrieNode root = new TrieNode();

        for (String word : words) {
            insert(word, root);
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, root, result);
            }
        }

        return result;
    }

    private void insert(String word, TrieNode root) {

        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.word = word;
    }

    private void dfs(char[][] board, int row, int col,
                     TrieNode current, List<String> result) {

        if (row < 0 || col < 0 || row >= board.length
                || col >= board[0].length) {
            return;
        }

        char ch = board[row][col];

        if (ch == '#' || current.children[ch - 'a'] == null) {
            return;
        }

        current = current.children[ch - 'a'];

        if (current.word != null) {
            result.add(current.word);
            current.word = null;
        }

        board[row][col] = '#';

        dfs(board, row + 1, col, current, result);
        dfs(board, row - 1, col, current, result);
        dfs(board, row, col + 1, current, result);
        dfs(board, row, col - 1, current, result);

        board[row][col] = ch;
    }
}