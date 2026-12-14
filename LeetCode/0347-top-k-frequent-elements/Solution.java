class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap <Integer,Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int resultset[] = map.entrySet().stream().sorted((a,b)->b.getValue()-a.getValue()).limit(k).mapToInt(entry->entry.getKey()).toArray();
        return resultset;
    }
}