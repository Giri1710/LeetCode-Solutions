class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String, List<String>> map= new HashMap<>();

        for(String str : strs){

            String word = str;
            char ch[] = word.toCharArray();
            Arrays.sort(ch);
            String sortedWord = new String(ch);

            map.computeIfAbsent(sortedWord, key->new ArrayList<>()).add(word);
        }
        return new ArrayList<>(map.values());
    }
}