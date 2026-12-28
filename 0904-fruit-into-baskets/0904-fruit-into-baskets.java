class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer> map = new HashMap<>();

        int low=0;
        int ans=Integer.MIN_VALUE;

        for(int high=0;high<fruits.length;high++){
            int x=fruits[high];
        map.put(x,map.getOrDefault(x,0)+1);

        while(map.size()>2){
            int y=fruits[low];
            map.put(y,map.getOrDefault(y,0)-1);

            if(map.get(y)==0){
                map.remove(y);
            }
            low++;
        }
         if(map.size()<=2){
          int len=high-low+1;
          ans=Math.max(len,ans);
         }
        }
        return ans;
    }
    
}