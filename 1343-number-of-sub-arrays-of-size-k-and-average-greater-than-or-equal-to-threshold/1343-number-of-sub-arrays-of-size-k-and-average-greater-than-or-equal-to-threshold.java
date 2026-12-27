class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int low = 0;
         int sum =0;
         for(int i=0;i<k;i++){
        sum=sum+arr[i];
         }
         int count=0;
         if(sum/k >= threshold){
            count++;
         }
         for(int high =k;high<arr.length;high++){
            sum=sum-arr[low];
            low++;
            sum=sum+arr[high];
            if(sum / k >= threshold){
                count++;
            }
         }
         return count;
    }
}