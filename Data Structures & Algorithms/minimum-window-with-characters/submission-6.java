class Solution {
    public String minWindow(String s, String t) {
    if(t.isEmpty()) return "";
	Map<Character, Integer> countT = new HashMap<>();
	for(char c : t.toCharArray())
		countT.put(c, countT.getOrDefault(c, 0) + 1);
	
	int resLen = Integer.MAX_VALUE;
	int[] res = {-1, -1};
	int left = 0;
	int have = 0;
	int need = countT.size();
	Map<Character, Integer> window = new HashMap<>();
	
	for(int i = 0; i < s.length(); i++) {
		char c = s.charAt(i);		
		if(countT.containsKey(c)) {
			window.put(c,  window.getOrDefault(c, 0) + 1);
			if(window.get(c) == countT.get(c))
				have++;
		}
		while(have == need) {
			if(resLen > i - left + 1) {
				resLen = i - left + 1;
				res[0] = left;
				res[1] = i;
			}
			char out = s.charAt(left);
			if(countT.containsKey(out)) {
				window.put(out, window.get(out) - 1);
				if(window.get(out) < countT.get(out))
					have--;
			}
			left++;
		}	
	}
	return resLen == Integer.MAX_VALUE? "": s.substring(res[0], res[1] + 1);
    }
}
