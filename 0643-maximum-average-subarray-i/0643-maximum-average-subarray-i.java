class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int low = 0;
        int high =k-1;
        double sum =0;
        double max_res = Integer.MIN_VALUE;

        for(int i=0;i<=high;i++){
          sum=sum+nums[i];
        }
        double ans=sum /k;
        max_res=Math.max(max_res,ans);

        while(high<nums.length-1){
          sum=sum - nums[low];
          low++;
          high++;
          sum= sum + nums[high];
          ans=sum/k;
          
          max_res=Math.max(max_res,ans);
        }
        return max_res;
    }
}