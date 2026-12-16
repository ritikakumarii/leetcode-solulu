class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if(n<=2) return n;
        int[] dp1= new int[n];
        int[] dp2 = new int[n];

        dp1[0]=1;
        dp2[n-1]=1;
        
        // boolean changed=true;
        for(int i =1 ; i< n; i++){
            if(nums[i]>=nums[i-1]) dp1[i]=dp1[i-1]+1;
            else dp1[i]=1;
        }
        for(int i =n-2; i>=0 ; i--){
            if(nums[i]<=nums[i+1]) dp2[i]=dp2[i+1]+1;
            else dp2[i]=1;
        }
        int max=Math.max(dp1[n-1],dp2[0]);
        for(int i =0 ; i<n; i++){
        // if first elelment is changed
        if(i==0) max=Math.max(max,dp2[1]+1);
        // if last element is replaced
        else if(i==n-1) max= Math.max(max,dp1[n-2]+1);
        // if middle element is replaced
        else{
        max=Math.max(max,dp1[i-1]+1);
        max= Math.max(max,dp2[i+1]+1);
        if(nums[i-1]<=nums[i+1]) max= Math.max(max,dp1[i-1]+dp2[i+1]+1);
        }}

       return max; 
    }
}