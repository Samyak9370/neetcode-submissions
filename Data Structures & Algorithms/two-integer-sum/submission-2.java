class Solution {
    public int[] twoSum(int[] arr, int target) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int res[]=new int[2];
        for(int k=0;k<arr.length;k++){
            int r=target-arr[k];
            if(!hm.containsKey(r)){
                hm.put(arr[k],k);
            }else{
                 res[0]=hm.get(r);
                res[1]=k;
                return res;
            }
        }
        return res;
    }
}
