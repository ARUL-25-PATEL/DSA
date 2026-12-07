class Solution {
    public int minimumBuckets(String h) {
        char arr[] = h.toCharArray();
        int n = arr.length,count= 0;
        for(int i = 0;i<n;i++){
            char x = arr[i];
            if(x=='.') continue;
            else if(x=='H'){
                if(i-1>=0 && arr[i-1]=='x' || i+1<n && arr[i+1]=='x') continue;
                else  {
                    if(i+1<n && arr[i+1]=='.') {
                        arr[i+1] = 'x';
                        count++;
                    }else if(i-1>=0 && arr[i-1]=='.') {
                        arr[i-1] = 'x';
                        count++;
                    }else return -1;
                }
            }
        }
        return count;
    }
}