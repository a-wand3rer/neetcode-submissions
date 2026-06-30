class Solution {
    public int majorityElement(int[] nums) {
        int times = 0;
        int n = Integer.MIN_VALUE;
        Map<Integer, Integer> checks = new HashMap();
        Integer temp;

        for (int v : nums) {
            if (!checks.containsKey(v)) {
                temp = 0;
                checks.put(v, 1);
            } else {
                temp = checks.get(v);
                
            }

            checks.put(v, temp + 1);
                if (temp + 1 > times) {
                    times = temp + 1;
                    n = v;
                }
        }

        return n;
    }
}