class Solution {
    public int removeElement(int[] nums, int val) {
        if (nums.length == 1 && nums[0] == val) {
            return 0;
        }

        int result = nums.length;
        int i = 0; int j = nums.length - 1;

        while (i <= j) {
            if (nums[j] == val) {
                j--;
                result--;
                continue;
            }

            if (nums[i] == val) {
                nums[i] = nums[j];
                nums[j] = val;
            }

            i++;
        }

        return result;
    }
}