class Solution {
    public String reverseVowels(String s) {

        int left = 0;
        int right = s.length() - 1;

        char[] ch = s.toCharArray();

        while(left < right) {

            if(ch[left] == 'a' || ch[left] == 'A' ||
               ch[left] == 'e' || ch[left] == 'E' ||
               ch[left] == 'i' || ch[left] == 'I' ||
               ch[left] == 'o' || ch[left] == 'O' ||
               ch[left] == 'u' || ch[left] == 'U') {

                if(ch[right] == 'a' || ch[right] == 'A' ||
                   ch[right] == 'e' || ch[right] == 'E' ||
                   ch[right] == 'i' || ch[right] == 'I' ||
                   ch[right] == 'o' || ch[right] == 'O' ||
                   ch[right] == 'u' || ch[right] == 'U') {

                    char temp = ch[left];
                    ch[left] = ch[right];
                    ch[right] = temp;

                    left++;
                    right--;
                }
                else {
                    right--;
                }
            }
            else {
                left++;
            }
        }

        return new String(ch);
    }
}