class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum = 0;
        int cnt = 0 ;
        
        for( int i = 0 ; i <arr.length ; i++){
            sum += arr[i];

            if(i >= k - 1){
                int avg = sum / k;
                if(avg>= threshold ) cnt++;
                sum -= arr[i-k+1];
            }

        }
        return cnt;
    }
}