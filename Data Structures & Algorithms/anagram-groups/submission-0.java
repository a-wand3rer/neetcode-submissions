class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] carr = s.toCharArray();
            Arrays.sort(carr);
            String key = new String(carr);

            if (map.containsKey(key)) {
                map.compute(key, (k, v) -> {
                    v.add(s);
                    return v;
                });
            } else {
                List<String> v = new ArrayList<>();
                v.add(s);
                map.put(key, v);
            }
        }

        return map.values().stream().toList();
    }
}
