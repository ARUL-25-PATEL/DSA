class Solution {
    public int miceAndCheese(int[] r1, int[] r2, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> r1[a]-r2[a] - r1[b]+r2[b]);
        int sum = 0;
        for(int i = 0;i<r1.length;i++){
            pq.add(i);
            if(pq.size()>k) pq.poll();
            sum+=r2[i];
        } 
        while(pq.size()!=0){
            int i = pq.poll();
            sum+=r1[i];
            sum-=r2[i];
        }
        return sum;

    }
}