class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int max = (right - left) * Math.min(heights[left], heights[right]);
        while(left < right){
            if(Math.min(heights[left], heights[right]) == heights[left])
                left++;
            else
            right--;
            int temp = (right - left) * Math.min(heights[left], heights[right]);
            max = Math.max(max, temp);
        }
        return max;

    }
}
