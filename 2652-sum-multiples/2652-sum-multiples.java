class Solution {
    public int sumOfMultiples(int n) {
        int low=1;
        int high=n;
        int sum=0;
        while(low<=high){
            if(low%3==0 || low%5==0 || low%7==0){
                sum=sum+low;
                low++;
            }else{
                low++;
            }
        }
        return sum;
    }
}