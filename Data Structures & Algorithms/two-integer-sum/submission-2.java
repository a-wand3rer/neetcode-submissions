class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> checks = new HashMap<>();

		for (int i = 0; i < nums.length; i++) {
			if (checks.containsKey(target - nums[i])) {
				int j = checks.get(target - nums[i]);
				return i < j ? new int[]{i, j} : new int[]{j, i};
			}

			checks.put(nums[i], i);
		}

		return new int[2]	;
    }
}
