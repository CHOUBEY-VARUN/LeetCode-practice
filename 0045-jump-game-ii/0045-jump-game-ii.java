class Solution {
    public int jump(int[] nums) {
        int jumps = 0, farthest = 0, currentEnd = 0;
        for(int i = 0; i<nums.length; i++){
            if(currentEnd == nums.length-1)return jumps;
            farthest = Math.max(farthest,i+nums[i]);
            if(i == currentEnd){
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
}