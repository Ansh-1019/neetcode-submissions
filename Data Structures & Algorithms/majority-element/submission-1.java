class Solution {
    public int majorityElement(int[] nums) {
        int n= nums.length;
        Map<Integer,Integer> major = new HashMap<>();
        for (int num : nums) {
            major.put(num, major.getOrDefault(num, 0) + 1);

            if(major.get(num)>n/2){
                return num;
            }
        }
        return -1;
    }
}