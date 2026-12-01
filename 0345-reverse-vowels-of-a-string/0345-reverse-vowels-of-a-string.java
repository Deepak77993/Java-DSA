class Solution {
    public String reverseVowels(String s) {
        HashMap <Character,Integer> map=new HashMap<>();
        map.put('a',0);
        map.put('e',0);
        map.put('i',0);
        map.put('o',0);
        map.put('u',0);
        map.put('A',0);
        map.put('E',0);
        map.put('I',0);
        map.put('O',0);
        map.put('U',0);
        
        char arr[] = s.toCharArray();

       int i=0;
       int j=arr.length-1;

       while(i<j){
       
        if(map.containsKey(arr[i]) && map.containsKey(arr[j])){
            char temp=arr[i];
           arr[i]=arr[j];
           arr[j]=temp;
            i++;
            j--;
            continue;
        }
        if(! map.containsKey(arr[i])){
            i++;
        }else if(! map.containsKey(arr[j])){
            j--;
        }
       }
       return new String(arr);
    }
}