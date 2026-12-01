class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
         int n = nums.length;
        int[] output = new int[n - k + 1];
        Deque<Integer> window = new LinkedList<>();
        int  left = 0, right = 0;
        for(int i = 0; i < n; i++) {
        	while(!window.isEmpty() && nums[window.getLast()] < nums[right])
        		window.removeLast();
        	window.addLast(right);
        	if(left > window.getFirst())
        		window.removeFirst();
        	if(right + 1 >= k) {
        		output[left] = nums[window.getFirst()];
        		left++;
        	}
        	right++;
        }
        return output;
    }

}
