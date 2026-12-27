class Solution {
    public int[] numberOfPairs(int[] nums) {
        Arrays.sort(nums);
        int pairs = 0;
        int np = 0;
        int[] arr1 = new int[2]; 
        if(nums.length == 1){
            arr1[0] = 0;
            arr1[1] = 1;
            return arr1;
        }
        
        int i = 0;

for (; i < nums.length - 1; ) {
    if (nums[i] == nums[i + 1]) {
        pairs++;
        i += 2;
    } else {
        np++;
        i++;
    }
}

if (i < nums.length) {
    np++;
}
        
        int[] arr = new int[2];
        arr[0] = pairs ;
        arr[1] = np;
        return arr;
    }
}