class Solution {
    public int minimumCardPickup(int[] c) {
        int seen[] = new int[1000001];
        Arrays.fill(seen,-1);
        int ans  = 100000000;
        for(int i = 0;i<c.length;i++) {
            int x = c[i];
            if(seen[x]==-1) {
                seen[x] = i;
                continue;
            }
            ans  = Math.min(ans,i-seen[x]+1);
            seen[x] = i;
        }
        if(ans==100000000) return -1;
        return ans;
    }
}