class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty()) return "";
        Map<Character, Integer> countT = new HashMap<>();
        for(int i = 0; i < t.length(); i++){
            countT.put(t.charAt(i), countT.getOrDefault(t.charAt(i), 0) + 1);
        }

        int[] res = {-1, -1};
        int resLen = Integer.MAX_VALUE;
        int have = 0;
        int need = countT.size();
        int left = 0;
        Map<Character, Integer> countS = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(countT.containsKey(c)){
                countS.put(c, countS.getOrDefault(c, 0) + 1);
                if(countS.get(c) == countT.get(c))
                    have++;
            }
            while(have == need){
               if (i - left + 1 < resLen) {
                    resLen = i - left + 1;
                    res[0] = left;
                    res[1] = i;
                }
                char out = s.charAt(left);            
                if(countT.containsKey(out)){
                    countS.put(out, countS.get(out)-1);
                    if(countS.get(out) < countT.get(out))
                        have--;
                }
                left++;
            }          
        }
         return resLen == Integer.MAX_VALUE ? "" : s.substring(res[0], res[1] + 1);
    }
}
