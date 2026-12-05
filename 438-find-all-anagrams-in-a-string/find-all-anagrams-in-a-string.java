class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int feq1[] = new int[26];
        int feq2[] = new int[26];
        int j = 0;
        ArrayList<Integer> l = new ArrayList<>();
        for(char x : p.toCharArray()) feq2[x-'a']++;
        for(int i = 0;i<s.length();i++){
            char x = s.charAt(i);
            feq1[x-'a']++;
            while(feq1[x-'a']>feq2[x-'a']) {
                char y = s.charAt(j);
                feq1[y-'a']--;
                j++;
            }
            if(fun(feq1,feq2)) l.add(j);
        }
        return l;
    }
    boolean fun(int arr1[], int arr2[]) {
        for(int i = 0;i<26;i++) if(arr1[i]<arr2[i]) return false;
        return true;
    }
}