class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        int feq[] = new int[101];
        for(int i : b) feq[i]++;
        ArrayList<Integer> ans  = new ArrayList<>();
        for(int i = 1;i<101;i++) if(feq[i]%2==1) ans.add(i);
        return ans;
    }
}