class Solution {
    // public int longestsub(String text1 , String text2){
    //     int n = text1.length();
    //     int m= text2.length();
    //   if(n==0|| m==0) return 0;
    //   if(text1.charAt(n-1)==text2.charAt(m-1))return
    //   1+(longestsub(text1.substring(0,n-1),text2.substring(0,m-1)));
    //   else
    //   return Math.max(longestsub(text1.substring(0,n),text2.substring(0,m-1)),longestsub(text1.substring(0,n-1),text2.substring(0,m)));


    // }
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
}