class Solution {
    public boolean isPalindrome(String s) {
        String full_string = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        String reversed = new StringBuilder(full_string).reverse().toString();
        if(!(full_string.equals(reversed))){
            return false;
        }
        return true;
    }
}