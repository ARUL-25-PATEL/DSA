class Solution {
    public String smallestNumber(String p) {
        Stack<Integer> st = new Stack<>();
        int count = 0,n=p.length();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while(i<n){
            count++;
            int j = i;
            if(p.charAt(i)=='I') sb.append(count);
            else {
                while(j<n && p.charAt(j)=='D'){
                    st.push(count);
                    count++;
                    j++;
                }
                sb.append(count);
                while(st.size()!=0) sb.append(st.pop());
            }
            i = j+1;
        }
        if(sb.length()==n) sb.append(count+1);
        return sb.toString();
    }
}