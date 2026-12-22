class Solution {
    public int minDeletion(String s, int k) {
        int arr[] = new int[26];
        int n = s.length();
        for(int i =0;i<n;i++){
            arr[s.charAt(i)-'a']++;
        }
        Arrays.sort(arr);
        int i = 25-k,count=0;
        while(i>=0) {
            count += arr[i];
            i--;
        }
        return count;
    }
}