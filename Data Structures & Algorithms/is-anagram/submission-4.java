class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        Map<Character, Integer> first = new HashMap<>();
        Map<Character, Integer> second = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            first.put(s.charAt(i), first.getOrDefault(s.charAt(i), 0)+1);
        }
        for(int i = 0; i < t.length(); i++){
            second.put(t.charAt(i), second.getOrDefault(t.charAt(i), 0)+1);
        }

        for(int i = 0; i < s.length(); i++){
            if(!first.get(s.charAt(i)).equals(second.get(s.charAt(i))))
                return false;
        }

        return true;
    }
}
