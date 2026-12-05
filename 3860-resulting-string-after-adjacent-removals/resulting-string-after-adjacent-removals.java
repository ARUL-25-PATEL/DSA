class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (sb.length() > 0) {
                char last = sb.charAt(sb.length() - 1);
                if ((ch == 'a' && last == 'z') || (ch == 'z' && last == 'a') || (ch + 1 == last) || (ch - 1 == last)) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(ch);
        }
        
        return sb.toString();
    }
}