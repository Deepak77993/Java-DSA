class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> map =new HashMap<>();
        int max_fre=0;
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
           max_fre=Math.max(max_fre,map.get(num)); 
        }
        int count =0;
        
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue() == max_fre){
                count++;
            }
        }
        max_fre*=count;
        return max_fre;
    }
}