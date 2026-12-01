class Solution {
    public int characterReplacement(String s, int k) {
      
        int res = 0;
        for(int i = 0; i < s.length(); i ++){
            int maxf = 0;
            Map<Character, Integer> freq = new HashMap<>();
            for(int j = i; j < s.length(); j++){
                freq.put(s.charAt(j), freq.getOrDefault(s.charAt(j), 0) + 1);
                maxf = Math.max(maxf, freq.get(s.charAt(j)));
                if((j - i + 1) - maxf <= k) {
                    res = Math.max(res, j - i + 1);
                }
            }
        }
        return res;
    }
}
