class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
     Map<Character, Integer> count = new HashMap<>();
     for(int i = 0; i < s1.length(); i++){
        count.put(s1.charAt(i), count.getOrDefault(s1.charAt(i), 0) + 1);
     }
     int left = 0;
     int right = s1.length() - 1;
     while(right < s2.length()){
        while(right < s2.length() && !count.containsKey(s2.charAt(left))){
            left++;
            right++;
        }
        Map<Character, Integer> count2 = new HashMap<>();  
        for(int i = 0; i < s1.length() && left + i < s2.length(); i++){
            if(count.containsKey(s2.charAt(left + i))){
                count2.put(s2.charAt(left + i), count2.getOrDefault(s2.charAt(left + i), 0) + 1);
            }
            else break;
        }
        if(count2.equals(count)) return true; 
        left++;
        right++;     
     }
     return false;
    }
    
    }

