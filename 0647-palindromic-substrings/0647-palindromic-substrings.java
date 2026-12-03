class Solution {

    public static boolean check(String s){

        int i=0; 
        int j = s.length()-1;

        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }

        return true;
    }

    public int countSubstrings(String s) {
        
        int n = s.length();
        int cnt  = 0;


        StringBuilder sb = new StringBuilder(s);
        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                if(check(sb.substring(i,j+1).toString())== true){
                    cnt++;
                }
            }
        }

        return cnt;
    }
}