

class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Boolean> checks = new HashMap<>(); 

	   for (int i = 0; i < nums.length; i++) {
			if (checks.containsKey(nums[i])) {
				return true;
			}

			checks.put(nums[i], true);
	   }

	   return false;
    }
}