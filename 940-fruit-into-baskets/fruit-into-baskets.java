class Solution {
    public int totalFruit(int[] f) {
        int n = f.length;
        int feq[] = new int[n+1];
        int ans  = 0,count=0,j=0;
        for(int i = 0;i<n;i++){
            int x = f[i];
            if(feq[x]==0) count++;
            feq[x]++;
            while(count>2) {
                int y = f[j];
                feq[y]--;
                if(feq[y]==0) count--;
                j++;
            }
            ans = Math.max(ans,i-j+1);

        }
        return ans;

    }
}