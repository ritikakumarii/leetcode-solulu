//normal recursion
//  class Solution {
//     public int ways(int[] nums, int target,int i ){
//         if(i==nums.length){
//             if(target==0) return 1;
//             else return 0;
//         }
//         int add= ways(nums,target-nums[i],i+1);
//         int sub = ways(nums,target+nums[i],i+1);
//         return add+sub;
//     }
//     public int findTargetSumWays(int[] nums, int target) {
//       return ways(nums,target,0) ;
//     }
// }

// DP
class Solution {
    static int sum;
    public int ways(int[] nums, int target,int i,int[][] dp,int res ){
        if(i==nums.length){
            if(res==target) return  1;
            else return 0;
        }
        if(dp[i][res+sum]!=-1) return dp[i][res+sum];
        int add= ways(nums,target,i+1,dp,res+nums[i]);
        int sub = ways(nums,target,i+1,dp,res-nums[i]);
        return add+sub;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        sum=0;
        for(int ele: nums) sum+=ele;
        int[][] dp = new int[nums.length+1][2*sum+1];
        for(int i =0 ; i< dp.length; i++){
            for(int j =0 ; j<dp[0].length ; j++){
                dp[i][j]=-1;
            }
        }
      return ways(nums,target,0,dp,0) ;
    }
}