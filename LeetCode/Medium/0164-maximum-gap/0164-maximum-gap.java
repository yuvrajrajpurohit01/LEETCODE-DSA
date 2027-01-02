class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);
        int maxd = 0;
        if(nums.length == 1) return 0;
        
        for(int i = 1 ; i<nums.length ; i++){
            maxd = Math.max(maxd,nums[i]-nums[i-1]);
        }

        return maxd;
    }
}