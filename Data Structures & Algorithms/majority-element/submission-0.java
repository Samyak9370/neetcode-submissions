class Solution {
    public int majorityElement(int[] nums) {
    int ele=-1;
    int count=0;
    for(int i=0;i<nums.length;i++){
        if(count==0){
            count=1;
            ele=nums[i];
        }else if(nums[i]==ele){
            count++;
        }else{
            count--;
        }
    }
    int s=0;
    for(int b:nums){
        if(b==ele){
            s++;
        }
    }
    if(s>nums.length/2){
        return ele;
    }
    return -1;
    }
}