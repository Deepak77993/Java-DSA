class Solution {
    public int numberOfMatches(int n) {
        int count =0;
        while(n>1){
            int matches = n/2;
            int adv_team = n-matches;
            count = count + matches;
            n=adv_team;
        }
        return count;
    }
}