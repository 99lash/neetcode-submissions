class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;

        if (n <= 1) return false;
        
        HashMap map = new HashMap<Integer, Integer>();

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            map.put(num, ( (int) (map.getOrDefault(num, 0)) ) + 1);
            if ((int) map.get(num) > 1) return true;
        }
        return false;
    }
}