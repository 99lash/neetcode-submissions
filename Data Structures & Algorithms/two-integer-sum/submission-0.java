class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap map = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int missingNum = target-num;
            if (map.containsKey(missingNum))
                return new int[] {(int) map.get(missingNum), i};
            map.put(num, i);
        }
        return new int[] {};
    }
}
