class Solution {
    public List<Integer> bulbsLight(List<Integer> bulbs) {

        boolean light[] = new boolean[101];

        for(int num : bulbs) {
            light[num] = !light[num];
        }

        List<Integer> result = new ArrayList<>();

        for(int i=0; i<=100; i++) {
            if(light[i]) {
                result.add(i);
            }
        }
        return result;
    }
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        return bulbsLight(bulbs);
    }
}