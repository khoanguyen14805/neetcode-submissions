class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty()) return "";
	Map<Character, Integer> countT = new HashMap<>();
	for(char c : t.toCharArray())
		countT.put(c, countT.getOrDefault(c, 0) + 1);
	int resLen = Integer.MAX_VALUE;
	int[] res = {-1, -1};
	
	for(int i = 0; i < s.length(); i++) {
		Map<Character, Integer> window = new HashMap<>();
		for(int j = i; j < s.length(); j++) {
			char c = s.charAt(j);
			window.put(c, window.getOrDefault(c, 0) + 1);
			boolean flag = true;
			for(char a : countT.keySet()) {
				if(window.getOrDefault(a, 0) < countT.get(a)) {
					flag = false;
					break;
				}
			}
			if(flag && (j - i + 1) < resLen) {
				resLen = j - i + 1;
				res[0] = i;
				res[1] = j;
                break;
			}
		}
	}
	return resLen == Integer.MAX_VALUE? "": s.substring(res[0], res[1] + 1);
    }
}
