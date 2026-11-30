class Solution {
    public int maxSatisfaction(int[] s) {
        Arrays.sort(s);
        int n = s.length,ans = 0;
        for(int i = n ;i>0;i--) {
            int sum = 0,itr=i;
            for(int j = n-1;j>=0;j--) {
                sum += itr*s[j];
                itr--;
                if(itr==0) break;
            }
            ans = Math.max(ans,sum);
        }
        return ans;
    }
}