class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
for(int i=0; i<s.length(); i++){
    
                sb.append(s.charAt(i));
                int n = sb.length();

     if(n>=2){
        int first = sb.charAt(n-2)-'a';
        int second = sb.charAt(n-1)-'a';

        if(Math.abs(second-first) ==1 || Math.abs(second-first)== 25){
            sb.delete(n-2,n);
        }
     }


}

return sb.toString();
    }
}