class Solution {
    public int minLights(int[] l) {
        int n = l.length;
        int pre[] = new int[n];
        int suf[] = new int[n];
        int max = 0;
        for(int i = 0;i<n;i++){
            if(l[i]==0) {
                pre[i] = max;
            }
            else {
                pre[i] = l[i];
                 if(max<= l[i]) {
                    max = l[i];
                    max++;
                }
            }
            if(max!=0) max--;
        } 
        max = 0;
        for(int i = n-1;i>=0;i--){
            if(l[i]==0) {
                suf[i] = max;
            }
            else {
                suf[i] = l[i];
                if(max<= l[i]) {
                    max = l[i];
                    max++;
                }
               
            }
            if(max!=0) max--;
        } 
        int i = 0,count = 0;
        while(i<n) {
            if(pre[i]==0 && suf[i]==0) {
                count ++;
                i+=3;
            }else i++;
        }
        return count;
    }
}