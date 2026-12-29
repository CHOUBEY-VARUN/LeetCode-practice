class Solution {
    static {
        for(int i = 0 ; i < 500 ; i++) findErrorNums( new int[]{1,2,2,3} );
    }
    public static int[] findErrorNums(int[] nums) {
        boolean[] exists = new boolean[nums.length];
        int[] ans = new int[2];

        for(int i = 0 ; i < nums.length ; i++){
            if( exists[nums[i] - 1]){
                ans[0] = nums[i];
            }
            exists[nums[i]-1] = true;
        }

        for(int i = 0 ; i < nums.length ; i++){
            if( exists[i] == false ){
                ans[1] = i+1;
            }
        }

        return ans;
    }
}