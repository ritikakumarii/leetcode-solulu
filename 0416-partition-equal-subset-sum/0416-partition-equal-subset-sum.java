class Solution {
    private boolean subset(int i, int[] arr, int target, int[][] dp) {
    if (i == arr.length) {
        if (target == 0) return true;
        else return false;
    }

    if (dp[i][target] != -1) return (dp[i][target] == 1);

    boolean ans = false;
    boolean skip = subset(i + 1, arr, target, dp);

    if (target - arr[i] < 0) {
        ans = skip;
    } else {
        boolean pick = subset(i + 1, arr, target - arr[i], dp);
        ans = pick || skip;
    }

    dp[i][target] = (ans) ? 1 : 0;
    return ans;
}
    public boolean canPartition(int[] nums) {
     int n = nums.length;
     int total=0;
     for(int i =0 ; i<n ; i++){
     total+=nums[i];
     } 
     if(total%2!=0) return false; 
     int[][] dp = new int[nums.length][total/2+1];
     for(int i=0 ; i<dp.length ; i++){
        for(int j =0; j<dp[0].length; j++) dp[i][j]=-1;
     }
     return subset(0,nums,total/2,dp);
    }
}