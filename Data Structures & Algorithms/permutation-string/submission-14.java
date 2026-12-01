class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
     Map<Character, Integer> counts1 = new HashMap<>();
	Map<Character, Integer> counts2 = new HashMap<>();
	for(int i = 0; i < s1.length(); i++) {
		counts1.put(s1.charAt(i), counts1.getOrDefault(s1.charAt(i), 0) + 1);
		counts2.put(s2.charAt(i), counts2.getOrDefault(s2.charAt(i), 0) + 1);
	}
	if(counts1.equals(counts2)) return true;
	int left = 0;
	for(int right = s1.length(); right < s2.length(); right++) {
		char in = s2.charAt(right);
		char out = s2.charAt(left);
		counts2.put(in, counts2.getOrDefault(in, 0) + 1);
		if(counts2.get(out) == 1) 
			counts2.remove(out);
		else
			counts2.put(out, counts2.get(out) - 1);
		if(counts2.equals(counts1)) return true;
		left++;
	}
	return false;

    }
    
    }

