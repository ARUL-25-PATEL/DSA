class Solution {
    public long countSubstrings(String s, char c) {
        long count = 0,ans=0;
        for(char x : s.toCharArray()) if(x==c) {
            count++;
            ans +=count-1;
        } 
        return ans+count;
    }
}