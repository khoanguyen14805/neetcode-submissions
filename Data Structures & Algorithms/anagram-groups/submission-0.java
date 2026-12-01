class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        boolean[] visited = new boolean[strs.length];
        for(int i = 0; i < strs.length ; i++){
            if(visited[i]) continue;
            String s = strs[i];
            List<String> subList = new ArrayList<>();
            for(int j = i; j < strs.length; j++){
                if(isAnagram(s, strs[j]) && !visited[j]){
                     subList.add(strs[j]);
                     visited[j] = true;
                }
                   
            }
            if(!subList.isEmpty())
            list.add(subList);
        }
        return list;
    }
    public static boolean isAnagram(String s, String t){
        if(s.length() != t.length()) return false;
        Map<Character, Integer> stringS = new HashMap<>();
        Map<Character, Integer> stringT = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char charS = s.charAt(i);
            char charT = t.charAt(i);
            stringS.put(charS, stringS.getOrDefault(charS, 0) + 1);
            stringT.put(charT, stringT.getOrDefault(charT, 0) + 1);
        }

        return stringS.equals(stringT);
    }
}
