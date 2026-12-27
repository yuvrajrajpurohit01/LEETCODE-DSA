class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int idx1 = 0;
        int idx2 = 0;
        int cnt = 0;
        while(idx1<g.length && idx2<s.length){
            if(g[idx1]<=s[idx2]){
                cnt++;
                idx1++;
                idx2++;
            }
            else idx2++;
        }
        return cnt;
    }
}