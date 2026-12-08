class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] arr = new long[nums.length];
        long sum = 0;

        for(int i = nums.length - 1; i >= 0; i--){
            sum += nums[i];
            arr[i] = sum;
        }

        long min = Long.MAX_VALUE;
        int ans = 0;

        for(int j = 0; j < nums.length; j++){

            long n1 = arr[0] - arr[j] + nums[j];
            long n2 = arr[j] - nums[j];

            long left = n1 / (j + 1);

            long right = 0;

            if(j != nums.length - 1){
                right = n2 / (nums.length - j - 1);
            }

            long diff = Math.abs(left - right);

            if(diff < min){
                min = diff;
                ans = j;
            }
        }

        return ans;
    }
}