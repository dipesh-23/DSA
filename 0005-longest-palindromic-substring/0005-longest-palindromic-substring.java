class Solution {
    public String longestPalindrome(String s) {
        
        int n = s.length();
        int max = Integer.MIN_VALUE;
        String ans = "";

        int[][] dp = new int[n][n];

        for(int i=0; i<n; i++){
            Arrays.fill(dp[i],-1);
        }

        for(int l=1; l<=n; l++){
            for(int i=0; i+l-1<n; i++){

                int j = i+l-1;
                if(i==j){
                    dp[i][j]=1;
                }else if( l ==2 && s.charAt(i) == s.charAt(j)){
                    dp[i][j] =1;
                }else{
                    if((s.charAt(i) == s.charAt(j)) && (dp[i+1][j-1] == 1)){
                        dp[i][j] = 1;
                    }
                }

                if(dp[i][j] ==1 && ((j-i) > max)){
                    max = j-i;
                    ans = s.substring(i,j+1);
                }
            }
        }

        return ans;
    }
}