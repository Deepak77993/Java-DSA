class Solution {
    public int threeSumClosest(int[] nums, int target) {
          Arrays.sort(nums);
      int max_diff = Integer.MAX_VALUE;
      int ans=0;
        for(int i=0;i<nums.length-2;i++){
            

            int left=i+1;
            int right=nums.length-1;
           
            while(left<right){
                int sum = nums[left]+nums[right]+nums[i];

                int diff = Math.abs(target - sum);
                
                if(max_diff>diff){
                        max_diff=diff;
                        ans=sum;
                    }
                if(sum==target){
                    return sum;
                  
                
              
                }
                else if(sum < target ){
                    left++;
                }else{
                    right--;
                }
            }
        }
        return ans;
    }
}