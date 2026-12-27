class Solution {
    public String maximumBinaryString(String binary) {
        
        int firstidx = -1;
        int zeroes = 0;
        char[] bina = binary.toCharArray();
        for(int i = 0 ; i<bina.length ; i++){
            if(bina[i] == '0' && firstidx == -1){
                firstidx = i;
            }
            if(bina[i] == '0'){
                zeroes++;
            }
        }
        int zeroidx = firstidx + zeroes -1;

        StringBuilder bin = new StringBuilder();

for (int j = 0; j < bina.length; j++) {
    if (j == zeroidx) {
        bin.append('0');
    } else {
        bin.append('1');
    }
}

return bin.toString();
    }
}