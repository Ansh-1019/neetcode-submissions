class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> major = new HashMap<>();
        for (int num : nums) {
            major.put(num, major.getOrDefault(num, 0) + 1);
        }
         int maxFreq = 0;
        int mostFrequentNum = -1;

        for (Map.Entry<Integer, Integer> entry : major.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                mostFrequentNum = entry.getKey();
            }
        }return mostFrequentNum;
    }
}