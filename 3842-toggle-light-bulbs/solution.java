// 3 ms | 45.9 MB
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] status = new boolean[101];
        List<Integer> result = new ArrayList<>();

        for (int bulb : bulbs) {
            if (status[bulb] == false) {
                status[bulb] = true;
            } else {
                status[bulb] = false;
            }
        }

        for (int i = 1; i <= 100; i++) {
            if (status[i] == true) {
                result.add(i);
            }
        }

        return result;
    }
}