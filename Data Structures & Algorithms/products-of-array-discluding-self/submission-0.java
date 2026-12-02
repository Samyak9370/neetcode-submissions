class Solution {
    public int[] productExceptSelf(int[] arr) {
        int pre[]=new int[arr.length];
        int suf[]=new int[arr.length];
        int out[]=new int[arr.length];
        pre[0]=1;
        for(int i=1;i<arr.length;i++){
            pre[i]=arr[i-1]*pre[i-1];
        }
         suf[arr.length-1]=1;
        for(int i=arr.length-2;i>=0;i--){
        suf[i]=arr[i+1]*suf[i+1];
        }
        int m=0;
        while(m<arr.length){
            out[m]=pre[m]*suf[m];
            m++;
        }
        return out;

    }
}  
