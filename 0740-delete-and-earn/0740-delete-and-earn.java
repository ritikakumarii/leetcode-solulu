class Solution {
    public int rob(int[] arr,int i,int[] dp ){
        if(i>arr.length-1) return 0;
        if(dp[i]!=-1) return dp[i];
        int skip = rob(arr,i+1,dp);
        int pick = arr[i]+rob(arr,i+2,dp);
        return dp[i]=Math.max(pick,skip);

    }
    public int deleteAndEarn(int[] nums) {
     int n = nums.length;
     int max=0;
     Arrays.sort(nums);

     int[] points = new int[nums[n-1]+1];
     Arrays.fill(points,0);
     for(int i =0 ; i< n ; i++){
        points[nums[i]]+=nums[i];
     }
     int[] dp = new int[nums[n-1]+1];
      Arrays.fill(dp,-1);
     return rob(points,0,dp);
    }   
    
}