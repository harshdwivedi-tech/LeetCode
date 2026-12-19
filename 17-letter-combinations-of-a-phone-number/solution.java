// 4 ms | 48.6 MB
class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if (digits.length() == 0) {
            return result;
        }

        String[] mapping = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        backtrack(digits, mapping, 0, "", result);

        return result;
    }

    private void backtrack(String digits, String[] mapping,
                           int index, String current,
                           List<String> result) {

        if (index == digits.length()) {
            result.add(current);
            return;
        }

        int digit = digits.charAt(index) - '0';
        String letters = mapping[digit];

        for (char ch : letters.toCharArray()) {
            backtrack(digits, mapping, index + 1,
                      current + ch, result);
        }
    }
}