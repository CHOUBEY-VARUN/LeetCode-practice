class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> prefix = new HashMap<>();
        prefix.put(0,1);
        int sum = 0;
        int count = 0;
        for(int i = 0; i<nums.length; i++){
            sum += nums[i];
            int needed = sum - k;
            count += prefix.getOrDefault(needed,0);
            prefix.put(sum,prefix.getOrDefault(sum,0)+1);
        }
        return count;
    }
}