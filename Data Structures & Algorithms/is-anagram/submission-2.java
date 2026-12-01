class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> stringS = new HashMap<>();
        Map<Character, Integer> stringT = new HashMap<>();
        if(s.length() != t.length()) return false;
        for(int i = 0; i < s.length(); i++){
            char charS = s.charAt(i);
            char charT = t.charAt(i);
            stringS.put(charS, stringS.getOrDefault(charS, 0) +1);
            stringT.put(charT, stringT.getOrDefault(charT, 0) +1);
        }
        
        return stringS.equals(stringT);
    }
}
