class Solution {
    public int maxConsecutive(int b, int t, int[] s) {
        Arrays.sort(s);
        int count  = 0,n=s.length;
        count  = s[0]-b;
        for(int i = 1;i<n;i++) count = Math.max(count, s[i]-s[i-1]-1);
        count  = Math.max(count, t-s[n-1]);
        return count;
    }
}