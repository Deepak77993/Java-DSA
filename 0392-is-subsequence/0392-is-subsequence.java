class Solution {
    public boolean isSubsequence(String s, String t) {
        int i =0;
        int j=0;
        int p = s.length();
        int m = t.length();

        while(i<p && j<m){
            char ch =s.charAt(i);
            char ch2=t.charAt(j);
           
            if(ch == ch2){
                i++;
                j++;
            }else{
                j++;
            }
        }
       return i==p;
    }
}