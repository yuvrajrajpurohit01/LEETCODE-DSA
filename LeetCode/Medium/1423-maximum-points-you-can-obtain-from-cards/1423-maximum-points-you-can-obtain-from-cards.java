class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        int n = cardPoints.length;
        int ans = Integer.MAX_VALUE;
        int total = 0;

        for(int j = 0; j < n; j++) {
            total += cardPoints[j];
        }

        int windowSize = n - k;

        if(windowSize == 0) return total;

        for(int i = 0; i < n; i++) {

            sum += cardPoints[i];

            if(i >= windowSize - 1) {

                ans = Math.min(ans, sum);

                sum -= cardPoints[i - windowSize + 1];
            }
        }

        return total - ans;
        
    }
}