class Solution {

    public String encode(List<String> strs) {
        String res = "";
        for(String s : strs)
            res =res + s + ";";
        return res;
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        String s = "";
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) != ';')
                s += str.charAt(i);
            else{
                list.add(s);
                s = "";
            }
        }
        return list;
    }
}
