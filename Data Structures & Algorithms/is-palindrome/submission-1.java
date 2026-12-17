class Solution {
    public boolean isPalindrome(String s) {
        boolean out = true;
        String result = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        for(int i = 0; i<result.length()/2; i++){
            if(result.charAt(i) != result.charAt(result.length()-i-1)){
                out = false;
                break;
            }
    } return out;
    }
}
