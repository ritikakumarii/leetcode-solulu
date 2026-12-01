class Solution {
    public long find(int[] coins,int amount, int i ,long[][] dp){
        if(i==coins.length) {
            if(amount==0)return 0;
            else return Integer.MAX_VALUE;
        }
        long skip= find(coins,amount,i+1,dp);
        if(amount-coins[i]<0) return dp[i][amount]= skip;
        if(dp[i][amount]!=-1) return dp[i][amount];
        long pick=1+ find(coins,amount-coins[i],i,dp);
        return dp[i][amount]=Math.min(skip,pick);
    }
    public int coinChange(int[] coins, int amount) {
    int n = coins.length;
    long[][] dp = new long[coins.length][amount+1];
    for(int i =0 ; i<dp.length ; i++){
        for(int j=0 ; j<dp[0].length ; j++){
            dp[i][j]=-1;
        }
    }
    int ans=(int)find(coins,amount,0,dp);
    if(ans==Integer.MAX_VALUE) return-1;
    return ans;    
    }
}