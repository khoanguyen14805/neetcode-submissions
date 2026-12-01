class Solution {
    public int longestConsecutive(int[] nums) {
        int longestSeq = 0;
        Set<Integer> set = new HashSet<>();
        for(int e : nums)
            set.add(e);
        for(int i = 0; i < nums.length; i++){
            int num = nums[i];
            if(!set.contains(num)) continue;
            if(!set.contains(num -1)){
                int count = 1;
                while(true){
                    if(set.contains(num +1)){
                        count ++;
                        num++;
                    }
                    else
                        break;
                }
                longestSeq = Math.max(longestSeq, count);
            }
        }
    return longestSeq;
    }
}
