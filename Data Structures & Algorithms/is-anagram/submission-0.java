class Solution {
    public boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) {
			return false;
		}

		int sl = 0;
		Map<Character, Integer> checks1 = new HashMap<>();
		Map<Character, Integer> checks2 = new HashMap<>();

		while (sl < s.length()) {
			checks1.compute(
				s.charAt(sl),
				(k, v) -> v == null ? 0 : v + 1
			);

			checks2.compute(
				t.charAt(sl),
				(k, v) -> v == null ? 0 : v + 1
			);

			sl++;
		}

		return checks1.equals(checks2);
    }
}
