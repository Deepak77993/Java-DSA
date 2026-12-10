class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int leftSum[] = new int[n];
        leftSum[0]=0;
        int rightSum[] = new int[n];
        rightSum[n-1]=0;
        int ans[] = new int[n];
        
        for(int i=0; i<n-1 ;i++){
            leftSum[i+1]=leftSum[i] + nums[i];
            rightSum[n-i-2]=rightSum[n-i-1] + nums[n-i-1];
             
        }
        for(int k=0;k<n;k++){
            ans[k]=Math.abs(leftSum[k] - rightSum[k]);
        }
      
        return ans;
    }
}