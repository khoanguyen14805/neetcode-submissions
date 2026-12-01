class Solution {
    public int longestConsecutive(int[] nums) {
        int longestSeq = 0;
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            int cur = nums[i];
            int count = 1;
            for(int j = i + 1; j < nums.length; j++){
                if(nums[j] - cur == 1){
                    count++;
                    cur = nums[j];
                    i++;
                }
                else if(nums[j] - cur > 1)
                    break;
            }
        longestSeq = Math.max(longestSeq, count);
        }
    return longestSeq;
    }
}
