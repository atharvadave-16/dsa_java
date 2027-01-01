class Solution {
    public int majorityElement(int[] nums) {
        int a = 0;
        int b =0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == nums[b]){
                a++;
            }else{
                a--;
               if( a==0){b = i;
               a = 1;}
            }
        }return nums[b];
    }
}
