class Solution {
    public int countDays(int days, int[][] m) {
        Arrays.sort(m, (a, b) -> {
            if (a[0] == b[0])
                return b[1] - a[1];
            return a[0] - b[0];
        });

        int count = 0, n = m.length, i = 1, prev = m[0][1];
        count += m[0][0] - 1;
        while (i < n) {
            if (prev >= m[i][0]) {
                prev = Math.max(prev, m[i][1]);

            } else {
                count += m[i][0] - prev - 1;
                prev = Math.max(prev, m[i][1]);
            }
            i++;
        }
        count += days - prev;
        return count;
    }
}