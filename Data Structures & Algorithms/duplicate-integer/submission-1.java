class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        if (n <= 1) return false;

        Arrays.sort(nums);
        int prevNum = nums[0];

        for (int i = 1; i < n; i++) {
            if (prevNum == nums[i])
                return true;
            prevNum = nums[i];
        }
        return false;
    }
}