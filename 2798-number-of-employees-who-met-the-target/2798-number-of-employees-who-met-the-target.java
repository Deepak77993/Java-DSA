class Solution {
    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {
        Arrays.sort(hours);
        int count = 0;
        for(int i : hours){
            if(i>=target){
                count++;
            }
        }
        return count;
    }
}