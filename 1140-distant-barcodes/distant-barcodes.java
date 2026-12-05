class Solution {
    public int[] rearrangeBarcodes(int[] ba) {
        int feq[] = new int[10001];
        int n = ba.length;
        for(int  i : ba) feq[i]++;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)-> -feq[a]+feq[b]);
        for(int i = 0 ;i<10001;i++) if(feq[i]!=0) pq.add(i);
        for(int i = 0;i<n;i+=2) {
            if(feq[pq.peek()]==0) pq.poll();
            ba[i] = pq.peek();
            feq[pq.peek()]--;
        }
         for(int i = 1;i<n;i+=2) {
            if(feq[pq.peek()]==0) pq.poll();
            ba[i] = pq.peek();
            feq[pq.peek()]--;
        }
        return ba;
    }
}