class Solution {
    public int twoCitySchedCost(int[][] c) {

        Arrays.sort(c, (a, b) ->
            (a[0] - a[1]) - (b[0] - b[1])
        );

        int n = c.length / 2;
        int sum = 0;

        for(int i = 0; i < n; i++) {
            sum += c[i][0];
        }

        for(int i = n; i < c.length; i++) {
            sum += c[i][1];
        }

        return sum;
    }
}