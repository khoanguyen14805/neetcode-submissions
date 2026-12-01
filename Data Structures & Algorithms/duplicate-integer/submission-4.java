class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            boolean res = set.add(nums[i]);
            if(!res)
                return true;
        }
        return false;
    }
}