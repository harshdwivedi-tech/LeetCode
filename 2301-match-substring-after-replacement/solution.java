// 379 ms | 46.3 MB
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for (char[] pair : mappings) {
            char oldChar = pair[0];
            char newChar = pair[1];

            if (!map.containsKey(oldChar)) {
                map.put(oldChar, new HashSet<>());
            }

            map.get(oldChar).add(newChar);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {

            boolean matched = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if (original == target) {
                    continue;
                }

                if (!map.containsKey(original) ||
                    !map.get(original).contains(target)) {

                    matched = false;
                    break;
                }
            }

            if (matched) {
                return true;
            }
        }

        return false;
    }
}