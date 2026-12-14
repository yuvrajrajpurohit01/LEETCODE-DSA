class Solution {
    public char findTheDifference(String s, String t) {
        char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        int left = 0;
        int right = 0;

        while (right < b.length) {

            if (left >= a.length || a[left] != b[right]) {
                return b[right];
            }

            right++;
            left++;
        }

        return ' ';
    }
}