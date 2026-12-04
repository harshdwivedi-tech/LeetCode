// 68 ms | 47.4 MB
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
    
        HashSet<String> words = new HashSet<>(wordList);

        if (!words.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        words.remove(beginWord);

        int length = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String current = queue.poll();

                if (current.equals(endWord)) {
                    return length;
                }

                char[] characters = current.toCharArray();

                for (int j = 0; j < characters.length; j++) {
                    char original = characters[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        characters[j] = ch;

                        String newWord = new String(characters);

                        if (words.contains(newWord)) {
                            queue.offer(newWord);
                            words.remove(newWord);
                        }
                    }
                    characters[j] = original;
                }
            }
            length++;
        }
        return 0;
    }
}