class Solution {
    int[][] dp;
    public int longestCommonSubsequence(String text1, String text2) {
          dp = new int[text1.length()][text2.length()];
          for(int i =0 ; i< dp.length ; i++){
            for(int j=0; j<dp[0].length ; j++){
                dp[i][j]=-1;
            }
          }
    return lcs(text1,text2,text1.length()-1,text2.length()-1);   
        
    }
    public int lcs(String a , String b,int i ,int j){
     if(i<0 || j<0 ) return  0;
     if(dp[i][j]!=-1) return dp[i][j];
     if(a.charAt(i)==b.charAt(j)) 
       return dp[i][j]=1+lcs(a,b,i-1,j-1);
     else
     return dp[i][j]=Math.max(lcs(a,b,i-1,j),lcs(a,b,i,j-1));
    }
    public int minDistance(String word1, String word2) {
        int m =word1.length();
        int n =word2.length();
        dp = new int[m][n];
        for(int i =0 ; i< dp.length; i++){
            for(int j =0 ; j<dp[0].length ; j++) dp[i][j]=-1;
        }
      int lenOfLcs = longestCommonSubsequence(word1,word2);
      int total_len = m+n;
      int ans = total_len-2*(lenOfLcs);
      return ans;
    }
}