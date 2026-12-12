class Solution {
    public void rotate(int[][] matrix ) {
        int n = matrix.length;
         inplaceTranspose(matrix, n);

        for ( int i = 0 ; i < n ; i++){
            reverseArray(matrix[i],n);
     
      
     }
    }
        public  void inplaceTranspose(int[][]a,int n){
 
       for( int i = 0 ; i < n ; i ++){
        for(int j = i ; j < n ; j ++){
            int temp = a[i][j];
            a[i][j]= a[j][i];
            a[j][i] = temp;

        }
       }
       
       
}
   public void  reverseArray(int[]a, int n){
     int i = 0 ;
     int j = n-1;
    
    while(i < j){
     
     int temp = a[i];
     a[i] = a[j];
     a[j] = temp ;
     i++;
     j--;


    }

   }

     
    

    
}  
    
