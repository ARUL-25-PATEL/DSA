class Solution {
    public int maxScore(int[] cp, int k) {
        int n = cp.length,sum=0,winsum=0,ans=0,j=0;
        k=n-k;
        for(int  i : cp) sum += i;
        if(k==0) return sum;
        for(int i = 0;i<n;i++) {
            winsum += cp[i];
            if(i-j+1>k) {
                winsum-=cp[j];
                j++;
            }
            if((i-j+1)==k) ans = Math.max(ans, sum-winsum);

        }
        return ans;
    }
}