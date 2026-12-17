class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder sb = new StringBuilder();
        int  n = s.length();
        for(int i=0; i<n;i+=2){
            sb.append(s.charAt(i));
            if(i+1<n){

                sb.append((char)(s.charAt(i) + (s.charAt(i+1)-'0')));
            }
        }

        return sb.toString();
    }
}