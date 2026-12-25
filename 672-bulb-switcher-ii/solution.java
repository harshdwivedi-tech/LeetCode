// 26 ms | 45.3 MB
class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<String> states = new HashSet<>();

        char[] bulbs = new char[n];
        Arrays.fill(bulbs, '1');

        states.add(new String(bulbs));

        for (int p = 0; p < presses; p++) {
            Set<String> nextStates = new HashSet<>();

            for (String state : states) {
                for (int button = 1; button <= 4; button++) {

                    char[] current = state.toCharArray();

                    for (int i = 0; i < n; i++) {
                        int position = i + 1;

                        if (button == 1 ||
                            (button == 2 && position % 2 == 0) ||
                            (button == 3 && position % 2 != 0) ||
                            (button == 4 && position % 3 == 1)) {

                            current[i] = current[i] == '1' ? '0' : '1';
                        }
                    }

                    nextStates.add(new String(current));
                }
            }

            states = nextStates;
        }

        return states.size();
    }
}