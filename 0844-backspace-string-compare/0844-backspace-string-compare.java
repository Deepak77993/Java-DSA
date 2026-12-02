class Solution {
    public String fn(String str){
      
       Stack <Character> st=new Stack<>();

       for(int i=0;i<str.length();i++){
        char ch = str.charAt(i);
         
          if(ch=='#'){
            if(!st.isEmpty()){
             st.pop();
            }
          }else{
            st.push(ch);
          }
       }
      StringBuilder sb=new StringBuilder();
      while(!st.isEmpty()){
        sb.append(st.pop());
      }
      return sb.toString();
    }
    public boolean backspaceCompare(String s, String t) {
        String a=fn(s);
        String b=fn(t);
       
       return a.equals(b);
    }
}