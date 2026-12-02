
    class Solution {
    public int minMergedValued(int[] nums) {
        long min = Long.MAX_VALUE;

        for (int i = 0; i < nums.length; i += 2) {
            long merged = concat(nums[i], nums[i + 1]);
            min = Math.min(min, merged);
        }

        return (int) min;
    }

    private long concat(int a, int b) {
        long multiplier = 10;
        int temp = b;
        while (temp >= 10) {
            multiplier *= 10;
            temp /= 10;
        }
        return a * multiplier + b;
}
    public int minMergedInteger(int[] nums) {
     return    minMergedValued(nums);
    }
}