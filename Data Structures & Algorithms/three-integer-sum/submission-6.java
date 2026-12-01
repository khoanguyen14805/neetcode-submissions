class Solution {
    public static List<List<Integer>> threeSum(int[] nums) {
	       List<List<Integer>> res = new ArrayList<>();
	       Arrays.sort(nums);
	       for(int i = 0; i < nums.length; i++) {
	    	   if(nums[i] > 0) break;
	    	   // Bỏ qua duplicate cho i
	           if (i > 0 && nums[i] == nums[i - 1]) continue;
	    	   int num = -nums[i];
	    	   int left = i + 1;
	    	   int right = nums.length -1;
	    	   while(left < right) {
	    		   int sum = nums[left] + nums[right];
	    		   if(sum < num) left++;
	    		   else if(sum > num) right--;
	    		   else {
	    			   res.add(Arrays.asList(nums[i], nums[left], nums[right]));
	    			   left++;
	    			   right--; 
	                   // Bỏ qua duplicate cho l
	                   while (left < right && nums[left] == nums[left - 1]) left++;
	                   // Bỏ qua duplicate cho r
	                   while (left < right && nums[right] == nums[right + 1]) right--;  			   
	    		   }
	    	   }
	       }
	       return res;
	    }
}
