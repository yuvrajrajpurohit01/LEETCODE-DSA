class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        int n = skill.length;
        long ski = skill[0] + skill[skill.length - 1];
        long sum = 0;
        for(int i = 0 ; i<skill.length/2 ; i++){
            if((skill[i] + skill[n-i-1]) != ski) return -1;
        }
        for(int j = 0 ; j<skill.length/2 ; j++){
            sum  += (skill[j] * skill[n-j-1]);
        } 

        return sum;
    }
}