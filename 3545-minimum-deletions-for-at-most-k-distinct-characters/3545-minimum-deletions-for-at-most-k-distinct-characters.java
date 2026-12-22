class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch :s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int size= map.size();
        if(size<=k) return 0;
         int count = 0;

        while (map.size() > k) {
            int min = Integer.MAX_VALUE;
            char delete = ' ';

            for (char key : map.keySet()) {
                if (map.get(key) < min) {
                    min = map.get(key);
                    delete = key;
                }
            }
              count += min;
            map.remove(delete);
        }
       return count; 
    }
}