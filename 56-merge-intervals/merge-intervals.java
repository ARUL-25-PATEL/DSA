class Solution {
    public int[][] merge(int[][] inl) {
        Arrays.sort(inl, (a, b) -> a[0] - b[0]);
        int n = inl.length, st = inl[0][0], end = inl[0][1];
        ArrayList<ArrayList<Integer>> temp = new ArrayList<>();
        for (int i = 1; i < n; i++) {
            if (inl[i][0] <= end)
                end = Math.max(end, inl[i][1]);
            else {
                ArrayList<Integer> l = new ArrayList<>();
                l.add(st);
                l.add(end);
                temp.add(l);
                st = inl[i][0];
                end = inl[i][1];
            }
        }
        ArrayList<Integer> l = new ArrayList<>();
        l.add(st);
        l.add(end);
        temp.add(l);
        int size = temp.size();
        int ans[][] = new int[size][2];
        for(int i = 0;i<size;i++){
            ans[i][0] = temp.get(i).get(0);
            ans[i][1] = temp.get(i).get(1);
        }
        return ans;
    }
}