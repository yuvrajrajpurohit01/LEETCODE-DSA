class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long first = 0;
        long second = 0;

        for(int i = 0 ; i <nums.length ; i++){
            long num = Math.abs((long)nums[i]);

            if(num > first){
                second = first;
                first = num;
            }
            else if (num > second){
                second = num;
            }
        }

        return first * second * 100000;


       
        
    }
}