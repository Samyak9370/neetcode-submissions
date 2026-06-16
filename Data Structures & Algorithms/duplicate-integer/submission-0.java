class Solution {
    public boolean hasDuplicate(int[] arr) {
        Arrays.sort(arr);
        int j=0;
        for(int i=1;i<arr.length;i++){
           if(arr[j]==arr[i]){
            return true;
           }
           j++;
        }
        return false;
    }
}