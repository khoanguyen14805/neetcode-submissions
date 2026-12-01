class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
           int n = nums.length;
        int[] output = new int[n - k + 1];
        int index = 0;
        Queue<int[]> queue = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for(int i = 0; i < n; i++) {
        	queue.offer(new int[] {nums[i], i});
            if(i + 1 >= k){
        	while(queue.peek()[1] <= i - k)
        		queue.poll();
        	output[index++] = queue.peek()[0];
            }
        }
        return output;
    }

}
