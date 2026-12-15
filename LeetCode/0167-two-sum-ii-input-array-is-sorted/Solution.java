class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap <Integer,Integer> map = new HashMap<>();
        int len = numbers.length;
        for(int i=0;i<len;i++){
            int complement = target-numbers[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement)+1,i+1};
            }
            map.put(numbers[i],i);
        }
        return new int[]{};
    }
}