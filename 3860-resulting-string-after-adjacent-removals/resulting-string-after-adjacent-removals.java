class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack();
        for (char x : s.toCharArray()) {
            if (st.isEmpty())
                st.push(x);
            else if (x == 'z' && st.peek() == 'a' ||
                    x == 'a' && st.peek() == 'z' ||
                    (char) (x + 1) == st.peek() ||
                    x == (char) (st.peek() + 1))
                st.pop();
            else
                st.push(x);
        }
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        
        return sb.reverse().toString();
    }
}