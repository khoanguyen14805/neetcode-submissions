class Solution {
    public int longestConsecutive(int[] nums) {
	        int longestSeq = 0;
	        Map<Integer, Integer> map = new HashMap<>();
	        for(int num : nums) {
                if(map.containsKey(num)) continue;
	        	int leftLength = map.getOrDefault(num-1, 0);
	        	int rightLength = map.getOrDefault(num+1, 0);
	        	//Tính độ dài dãy
	        	map.put(num, leftLength + rightLength + 1);
	        	//Cập nhật 2 đầu biên
	        	int totalLength = map.get(num);
	        	map.put(num - leftLength, totalLength);
	        	map.put(num + rightLength, totalLength);
	        	//Cập nhật kết quả
	        	longestSeq = Math.max(longestSeq, totalLength);
	        	
	        }
	       	    return longestSeq;
	    }
    
}
