class Solution {
    public int[] productExceptSelf(int[] nums) {
        int totalProduct = 1;
        boolean containsZero = false;
        int countZero = 0;
        for(int i = 0; i < nums.length; i++)
            if(nums[i] != 0)
                totalProduct *= nums[i];
            else{
                containsZero = true;
                countZero ++;
            }
        
        int[] arr = new int[nums.length];
        if(countZero > 1)
            for(int i = 0; i < nums.length; i++)
                arr[i] =0;
        else{
        if(containsZero)
            for(int i = 0; i < arr.length; i++){
                if(nums[i] == 0)
                    arr[i] = totalProduct;
                else
                    arr[i] = 0;
            }
        else
        for(int i = 0; i < arr.length; i++)
            arr[i] = totalProduct / nums[i];
        }
        return arr;
    }
    
}  
