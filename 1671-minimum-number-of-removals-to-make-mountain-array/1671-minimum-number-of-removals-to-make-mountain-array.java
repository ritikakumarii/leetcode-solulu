class Solution {
    public int minimumMountainRemovals(int[] nums) {
      int n = nums.length ;
      int[] dp1 = new int[n];
      int[] dp2 = new int[n];
      for(int i =0 ; i< n ;i++){
        for(int j =0 ; j<=i-1; j++){
            if(nums[j]<nums[i]){
                dp1[i]=Math.max(dp1[i],dp1[j]);
            }
        }
        dp1[i]+=1;
        // ans1= Math.max(ans,dp1[i]);
      } 
      for(int i =n-1 ; i>=0 ;i--){
        for(int j =i+1 ; j<n; j++){
            if(nums[j]<nums[i]){
                dp2[i]=Math.max(dp2[i],dp2[j]);
            }
        }
        dp2[i]+=1;
        // ans= Math.max(ans,dp2[i]);
      } int val=0;
      for(int i =0 ; i< n; i++){
        if(dp1[i]>1 && dp2[i]>1)
         val=Math.max(dp1[i]+dp2[i],val) ;
      }
      return n-(val-1);
    }
}