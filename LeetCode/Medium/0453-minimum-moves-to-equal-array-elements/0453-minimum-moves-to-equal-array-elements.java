class Solution {
    public int minMoves(int[] nums) {
        int ans = 0 ;
        int min = Integer.MAX_VALUE;
        

        for(int i = 0 ; i<nums.length; i++){
            min = Math.min(min,nums[i]);
            ans += nums[i];
        }
        return ans - nums.length * min;
    }
}