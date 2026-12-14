class Solution {
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Long> pq = new PriorityQueue<>();

        for (int i : nums) {
            pq.add((long) i);
        }

        int count = 0;

        while (pq.size() > 1 && pq.peek() < k) {
            long x = pq.poll();
            long y = pq.poll();

            long temp = x * 2 + y;

            pq.add(temp);
            count++;
        }

        return count;
    }
}