class Solution {
   int[][] dp;
     public int lcs(StringBuilder a , StringBuilder b,int i ,int j){
     if(i<0 || j<0 ) return  0;
     if(dp[i][j]!=-1) return dp[i][j];
     if(a.charAt(i)==b.charAt(j)) 
       return dp[i][j]=1+lcs(a,b,i-1,j-1);
     else
     return dp[i][j]=Math.max(lcs(a,b,i-1,j),lcs(a,b,i,j-1));
    }
    public int longestPalindromeSubseq(String s) {
     StringBuilder a = new StringBuilder(s);
     StringBuilder b = new StringBuilder(s).reverse();
     int m =a.length();
     int n = b.length();
     dp= new int[m][n];
     for(int i =0 ; i<dp.length ; i++){
        for(int j =0 ; j<dp[0].length ; j++){
            dp[i][j]=-1;
        }
     } 
     return lcs(a,b,m-1,n-1); 
    }
    public int minInsertions(String s) {
    dp = new int[s.length()][s.length()];
    for(int i =0 ; i<dp.length ; i++){
        for(int j=0 ; j< dp[0].length ; j++) dp[i][j]=-1;
    }
    int lenLCS = longestPalindromeSubseq(s);
     return s.length()-lenLCS;   
    }
}