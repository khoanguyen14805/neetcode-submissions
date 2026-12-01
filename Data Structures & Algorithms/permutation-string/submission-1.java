class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
      char[] arr1 = s1.toCharArray();
    Arrays.sort(arr1);
    String sorted1 = new String(arr1);
    for(int i = 0; i <= s2.length() - s1.length(); i++){
        String news2 = "";
        for(int j = 0; j < s1.length(); j++){
            news2 += s2.charAt(i + j);
        }
        char[] arr2 = news2.toCharArray();
        Arrays.sort(arr2);
        String sorted2 = new String(arr2);
        if(sorted2.equals(sorted1)) return true;
    }
    return false;
    }
}
