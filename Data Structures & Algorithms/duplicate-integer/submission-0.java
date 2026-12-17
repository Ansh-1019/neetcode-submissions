class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean out = false;
        for(int i = 0; i<nums.length-1; i++){
            for(int j=i+1; j<=nums.length-1;j++){
                if(nums[i]==nums[j]){
                    out= true;
                }
            }
        }return out;
    }
}