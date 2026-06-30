class Solution {
    public int[] getConcatenation(int[] nums) {
         int[] ans = new int[2 * nums.length];
        
        for (int idx = 0; idx < nums.length; idx++) {
           ans[idx] = nums[idx];
           ans[idx + nums.length] = nums[idx];
        }
        
        return ans;
    }
}