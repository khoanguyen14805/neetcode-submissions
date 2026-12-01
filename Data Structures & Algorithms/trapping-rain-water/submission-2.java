class Solution {
    public int trap(int[] height) {
        int total = 0;
        int l = 0;
        int r = height.length - 1;
        int maxLeft = height[l];
        int maxRight = height[r];
        while(l < r){
            if(maxLeft < maxRight){
                l++;
                maxLeft = Math.max(height[l], maxLeft);
                total += maxLeft - height[l];
            }
            else{
                r--;
                maxRight = Math.max(height[r], maxRight);
                total += maxRight - height[r];
            }
        }
        return total;
    }
}
