// 308 ms | 50.4 MB
class Solution {
    public String resultingString(String s) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char current = s.charAt(i);

            if (!stack.isEmpty()) {

                char previous = stack.peek();

                int difference = Math.abs(current - previous);

                if (difference == 1 || difference == 25) {
                    stack.pop();
                    continue;
                }
            }

            stack.push(current);
        }

        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.reverse().toString();
    }
}