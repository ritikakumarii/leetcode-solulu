 class Solution {
//     public int longestArithmetic(int[] nums) {
//     int n = nums.length;
//     if(n<=2) return n;
//     int[] dp1= new int[n];
//     int[] dp2= new int[n];    
//     int diff = nums[0]-nums[1];
//     dp1[0]=1;
//     dp1[1]=2;
//     for(int i =2; i < n ; i++){
//       if(nums[i]-nums[i-1]==diff) dp1[i]=dp1[i-1]+1;
//       else{
//         dp1[i]=1;
//         diff=nums[i]-nums[i-1];
//       }  
//     }
//       dp2[n-1]=1;
//       dp2[n-2]=2;
//       diff=nums[n-1]-nums[n-2];
//       for(int i=n-3; i>=0; i--){
//         if(nums[i]-nums[i+1]==diff)  dp2[i]=dp2[i+1]+1;
//         else{
//             dp2[i]=1;
//             diff=nums[i]-nums[i+1];
//         }
//       }
//       int max = Math.max(dp2[0],dp1[n-1]);
//       for(int i =0 ; i< n ; i++){
//         if(i==0) max=Math.max(max,dp2[1]+1);
//          else if(i==(n-1)) max=Math.max(max,dp1[n-2]+1);
//         else {
//             max=Math.max(max,dp1[i-1]+1);
//             max=Math.max(max,dp2[i+1]+1);
//              if (diff % 2 == 0) {
//                 diff /= 2;

//                 int left = 1;
//                 int right = 1;

//                 if (i >= 2 &&
//                     nums[i-1] - nums[i-2] == diff) {
//                     left = dp1[i-1];
//                 }

//                 if (i+2 < n &&
//                     nums[i+2] - nums[i+1] == diff) {
//                     right = dp2[i+1];
//                 }

//                 max = Math.max(max, left + right + 1);
//         }
//       }
//       }
    
//     return max;
//     }
// }

public int longestArithmetic(int[] nums) {
    int n = nums.length;

    int[] dp1 = new int[n];
    int[] dp2 = new int[n];
    int[] d = new int[n];

    for (int i = 1; i < n; i++) {
        d[i] = nums[i] - nums[i - 1];
    }

    Arrays.fill(dp1, 2);
    Arrays.fill(dp2, 2);

    dp1[0] = 1;
    dp2[n - 1] = 1;

    // Prefix
    for (int i = 2; i < n; i++) {
        if (d[i] == d[i - 1]) {
            dp1[i] = dp1[i - 1] + 1;
        }
    }

    // Suffix
    for (int i = n - 3; i >= 0; i--) {
        if (d[i + 1] == d[i + 2]) {
            dp2[i] = dp2[i + 1] + 1;
        }
    }

    int max = 3;

    for (int i = 0; i < n; i++) {
        max = Math.max(max, Math.max(dp1[i], dp2[i]));

        if (i > 0) {
            max = Math.max(max, dp1[i - 1] + 1);
        }

        if (i + 1 < n) {
            max = Math.max(max, dp2[i + 1] + 1);
        }

        if (i > 0 && i < n - 1) {
            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {
                diff /= 2;

                int len = 3;

                if (i > 1 && diff == d[i - 1]) {
                    len += dp1[i - 1] - 1;
                }

                if (i < n - 2 && diff == d[i + 2]) {
                    len += dp2[i + 1] - 1;
                }

                max = Math.max(max, len);
            }
        }
    }

    return Math.min(max, n);
}
 }