class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j] == target){
                int [] ary=new int[2];
                ary[0]=i;
                ary[1]=j;
                return ary;
            }
            }
           
        }
        return new int[0];
    }
}