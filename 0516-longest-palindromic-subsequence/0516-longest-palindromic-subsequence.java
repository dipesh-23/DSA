class Solution {

    public static int solve(String s, int i , int j ,int[][] t){

        if( i > j) return 0;

        if(i==j){
            return 1;
        }

        if(t[i][j] != -1){
            return t[i][j];
        }


        if(s.charAt(i) == s.charAt(j)){
            return t[i][j] = (2+ solve(s,i+1,j-1,t));
        }else{
            return t[i][j] = Math.max(solve(s,i+1,j,t),solve(s,i,j-1,t));
        }
    }


    public int longestPalindromeSubseq(String s) {
        
        int n = s.length();

        int[][] t = new int[n][n];

        for(int i=0; i<n; i++){
            Arrays.fill(t[i],-1);
        }

        return solve(s,0,n-1,t);
    }
}