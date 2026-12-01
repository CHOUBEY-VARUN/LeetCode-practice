class Solution {
    public int findMaxLength(int[] nums) {
        int result = 0;
        Map<Integer,Integer> map = new HashMap<>();
        int balance = 0;
        map.put(balance,-1);

        for(int i = 0; i<nums.length; i++){
            balance += (nums[i]==1)?1:-1;
            if(map.containsKey(balance)){
                result = Math.max(result,i - map.get(balance));
            }
            map.putIfAbsent(balance,i);
        }
        return result;
    }
}