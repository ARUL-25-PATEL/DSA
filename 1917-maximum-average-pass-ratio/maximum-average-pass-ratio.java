class Solution {
    public double maxAverageRatio(int[][] c, int es) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {

            double x = (double) (c[a][0] + 1) / (c[a][1] + 1)
                    - (double) c[a][0] / c[a][1];

            double y = (double) (c[b][0] + 1) / (c[b][1] + 1)
                    - (double) c[b][0] / c[b][1];

            return Double.compare(y, x);
        });

        int n = c.length;
        for (int i = 0; i < n; i++)
            pq.add(i);
        while (es != 0) {
            int x = pq.poll();
            es--;
            c[x][0]++;
            c[x][1]++;
            pq.add(x);
        }
        double sum = 0;
        while (pq.size() != 0) {
            int i = pq.poll();
            double r = (double) c[i][0] / (double) c[i][1];
            sum += r;
        }
        return sum / n;
    }
}