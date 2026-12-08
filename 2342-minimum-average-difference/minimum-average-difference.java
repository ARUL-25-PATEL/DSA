class Solution {
    public int minimumAverageDifference(int[] nums) {
        long right = 0,n=nums.length;
        for(int i : nums) right+=i;
        long left = 0,count = 100000000;
        int idx=-1;
        if(n==1) return 0;
        for(int i = 0;i<n;i++) {
            left += nums[i];
            right -= nums[i];
            long x = left/(i+1);
            long y = n-i-1==0 ? 0:right/(n-i-1);
            long sum = Math.abs(x-y);
            if(sum<count) {
                idx = i;
                count = sum;
            }
        }
        return idx;
    }
}