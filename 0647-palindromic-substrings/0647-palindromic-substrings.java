class Solution {

    public static boolean check(int i , int j , String s,int[][] dp){

        if(i>=j){
            dp[i][j] = 1;
            return true;
        }

        if(dp[i][j] != -1){
            return true;
        }

        if(s.charAt(i) == s.charAt(j)){
            return check(i+1,j-1,s,dp);
        }

        return false;
    }

    public int countSubstrings(String s) {
        
        int n = s.length();
        int cnt  = 0;

        int[][] dp = new int[n][n];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i],-1);
        }


        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                if(check(i,j,s,dp)== true){
                    cnt++;
                }
            }
        }

        return cnt;
    }
}