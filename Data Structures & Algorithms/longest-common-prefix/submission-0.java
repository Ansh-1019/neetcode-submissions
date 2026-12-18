class Solution {
    public String longestCommonPrefix(String[] strs) {
        String L = strs[0];
        for(int i=1; i<strs.length; i++){
            while (strs[i].indexOf(L) != 0){
                L = L.substring(0, L.length() - 1);
            }
        }
        return L;
    }
}