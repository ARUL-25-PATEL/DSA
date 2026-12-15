class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(char x : s.toCharArray()){
            if(x=='c' && st.size()>1) {
                char b = st.pop();
                char a = st.pop();
                if(b!='b' || a!='a') return false;

            }else st.push(x);
        }
        return st.size()==0;
    }
}