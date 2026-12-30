class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);
        Arrays.sort(discounts);

        double sum = 0;

        int left = prices.length - 1;
        int right = discounts.length -1;

        while (left >=0 && right >= 0){
                sum += prices[left] * (100.0 - discounts[right])/100.0;
                left--;
                right--;
        }
        while(left>=0){
                sum += prices[left];
                left--;
            }
        return sum;
    }
}