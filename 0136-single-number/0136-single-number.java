class Solution {
    public int singleNumber(int[] nums) {
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int number = nums[i];
            map.put(number,map.getOrDefault(number,0)+1);
        }
        for(int key : map.keySet()){
            if(map.get(key)==1){
                return key;
            }
        }
  return -1;
    }
}