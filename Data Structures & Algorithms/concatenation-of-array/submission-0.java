class Solution {
    public int[] getConcatenation(int[] nums) {
        int arr[]=new int[(nums.length)*2];
        for(int j=0;j<arr.length;j++){
            arr[j]=nums[j%nums.length];
        }
return arr;
    }
}