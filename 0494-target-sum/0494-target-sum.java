class Solution {
    public int ways(int[] nums, int target,int i ){
        if(i==nums.length){
            if(target==0) return 1;
            else return 0;
        }
        int add= ways(nums,target-nums[i],i+1);
        int sub = ways(nums,target+nums[i],i+1);
        return add+sub;
    }
    public int findTargetSumWays(int[] nums, int target) {
      return ways(nums,target,0) ;
    }
}