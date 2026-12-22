class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g); Arrays.sort(s);
        int child = 0, cookie = 0, cnt = 0;
        
        while (child < g.length && cookie < s.length){
            if (g[child] <= s[cookie]) {
                cnt++; child++; cookie++;
            } else cookie++;
        }

        return cnt;
    }
}