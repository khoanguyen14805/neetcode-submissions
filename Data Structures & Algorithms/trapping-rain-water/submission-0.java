class Solution {
    public int trap(int[] height) {
        int total = 0;
        int[] prefixMax = new int[height.length];
        int maxLeft = 0;
        for(int i = 0; i < height.length; i++){
            prefixMax[i] = maxLeft;
            if(height[i] > maxLeft)
                maxLeft = height[i];
        }

        int[] suffixMax = new int[height.length];
        int maxRight = 0;
        for(int i = height.length - 1; i >= 0; i--){
            suffixMax[i] = maxRight;
            if(height[i] > maxRight)
                maxRight = height[i];
        }
        
        for(int i = 0; i < height.length; i++){
            int area = Math.min(prefixMax[i], suffixMax[i]) - height[i];
            if(area > 0)
                total += area;
        }
        return total;
    }
}
