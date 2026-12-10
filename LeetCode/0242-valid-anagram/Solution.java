class Solution {
    public boolean isAnagram(String s, String t) {
        char ch1[] = s.toCharArray();
        char ch2[] = t.toCharArray();
        if(ch1.length!=ch2.length)return false;
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        int length= ch1.length;
        /*
        for(int i=0;i<length;i++){
            if(ch1[i]!=ch2[i]) return false;
        }
        return true;*/

                        //or

        return Arrays.equals(ch1,ch2);

    }
}