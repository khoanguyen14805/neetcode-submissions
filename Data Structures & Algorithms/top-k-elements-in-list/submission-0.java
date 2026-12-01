class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int e : nums){
            map.put(e, map.getOrDefault(e, 0) + 1);
        }
        int[] arr = new int[k];
        List<Integer> list = new ArrayList<>(map.keySet());
        list.sort((a,b) -> Integer.compare(map.get(b), map.get(a)));
        for(int i = 0; i < k; i++)
            arr[i] = list.get(i);

        return arr;
    }
}
