class Solution {
    public int characterReplacement(String s, int k) {
        int low=0;
        int ans=Integer.MIN_VALUE;
        int arr[] =new int[256];

        for( int high=0;high<s.length();high++){
            char x=s.charAt(high);
            arr[x]++;

            int len =high-low+1;
            int max_freq =0;
            for(int i=0;i<arr.length;i++){
               if(arr[i]>max_freq){
                max_freq=arr[i];
               }
            }


            int diff=len-max_freq;
            while(diff>k){
                char y = s.charAt(low);
                arr[y]--;
                low++;
                 len= high-low+1;
                 for(int i=0;i<arr.length;i++){
               if(arr[i]>max_freq){
                max_freq=arr[i];
               }
                 } 
                 diff=len-max_freq;
            }
            // diff<k and diff==k
            len =high-low+1;
            ans=Math.max(len,ans);
        }
        return ans;
    }
}