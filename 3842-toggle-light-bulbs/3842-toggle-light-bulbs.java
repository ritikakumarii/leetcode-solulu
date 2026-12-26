class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans= new ArrayList<>();
       boolean[] arr =new boolean[101];
       Arrays.fill(arr,false);
       for(int ele:bulbs){
        arr[ele]=!arr[ele];
       } 
       for(int i=0 ; i< arr.length ; i++){
        if(arr[i]) ans.add(i);
       }
       return ans;
    }
}