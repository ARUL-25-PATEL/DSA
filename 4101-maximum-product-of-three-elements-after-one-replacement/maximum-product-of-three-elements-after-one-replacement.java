class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long c1 = (long) nums[n-1]*(long)nums[n-2]*(long)100000;
        long c2 = (long) nums[n-1]*(long)nums[0]*(long)(-100000);
        long c3= (long) nums[0]*(long)nums[1]*(long)(100000);
        c2 = Math.max(c2,c3);
        return Math.max(c1,c2);
    }
}