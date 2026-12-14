class Solution {
    public long maximumScore(int[] nums, String s) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        long sum=0;
        for(int i = 0;i<s.length();i++) {
            char x  = s.charAt(i);
            if(x=='1' && pq.size()!=0 && nums[i]<pq.peek()) {
                sum += pq.poll();
                pq.add(nums[i]);
            }else if(x=='0') pq.add(nums[i]);
            else sum += nums[i];
        }
        return sum;
    }
}