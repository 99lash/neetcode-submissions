class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int c = 0;
        int max = 0;
        for (int num : nums) {
            c = (num == 1) ? c+1 : 0;
            max = Math.max(c, max);
        }
        // max = Math.max(c, max);
        return max;
    }
}