// 1 ms | 42.8 MB
class Solution {
    public String replaceDigits(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                result.append(s.charAt(i));
            } else {
                char previous = s.charAt(i - 1);
                int digit = s.charAt(i) - '0';

                char shifted = (char) (previous + digit);
                result.append(shifted);
            }
        }

        return result.toString();
    }
}