// 5 ms | 43.5 MB
class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if (map.size() <= k) {
            return 0;
        }

        List<Integer> frequencies = new ArrayList<>(map.values());
        Collections.sort(frequencies);

        int remove = map.size() - k;
        int deletions = 0;

        for (int i = 0; i < remove; i++) {
            deletions += frequencies.get(i);
        }

        return deletions;
    }
}