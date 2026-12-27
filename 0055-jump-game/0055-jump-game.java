class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length == 1)return true;
        int maxJump = nums[0];
        for(int i = 1; i<nums.length; i++){
            if(maxJump < i)return false;
            maxJump = Math.max(maxJump,i+nums[i]);
            if(maxJump >= nums.length-1)return true;
        }
        return false;
    }
}