class Solution {
    public boolean checkInclusion(String s1, String s2) {
       if(s1.length() > s2.length()) return false;
	int[] counts1 = new int[26];
	int[] counts2 = new int[26];
	for(int i = 0; i < s1.length(); i++) {
		counts1[s1.charAt(i) - 'a']++;
		counts2[s2.charAt(i) - 'a']++;
	}
	int matches = 0;
	for(int i = 0; i < 26; i++)
		if(counts1[i] == counts2[i])
			matches++;
	int left = 0;
	for(int right = s1.length(); right < s2.length(); right++) {
		if(matches == 26)
			return true;
		
		int indexIn = s2.charAt(right) - 'a';
		counts2[indexIn]++;
		if(counts1[indexIn] == counts2[indexIn]) 
			matches++;
		else if(counts1[indexIn] + 1 == counts2[indexIn])
			matches--;
		
		int indexOut = s2.charAt(left) - 'a';
		counts2[indexOut]--;
		if(counts1[indexOut] == counts2[indexOut])
			matches++;
		else if(counts1[indexOut] - 1 == counts2[indexOut])
			matches--;
		left++;		
	}
	return matches == 26;

    }
    
    }

