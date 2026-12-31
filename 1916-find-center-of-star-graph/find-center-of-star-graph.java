class Solution {
    public int findCenter(int[][] e) {
        int feq[] = new int[1000000];
        for(int i[] : e) {
            feq[i[0]]++;
            feq[i[1]]++;
        }
        int max = 0 , ans=0;
        for(int i = 0 ;i<1000000;i++) if(max<feq[i]) {
            ans = i;
            max = feq[i];
        }
        return ans;
    }
}