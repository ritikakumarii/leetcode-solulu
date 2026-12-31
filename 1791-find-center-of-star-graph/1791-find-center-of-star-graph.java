class Solution {
    public int findCenter(int[][] edges) {
        int val1 = edges[0][0];
        int val2 = edges[0][1];
        int ans=0;
       for(int i =1 ; i<edges.length ;i++){
        if(edges[i][0]==val1 || edges[i][1]==val1) return val1;
        else return val2;
       }
      
      return ans; 
    }
}