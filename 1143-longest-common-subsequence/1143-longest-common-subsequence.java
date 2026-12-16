class Solution {
    // public int helper(int i, int j, String s, String t, int[][] dp){
    //     if(i < 0 || j < 0){
    //         return 0;
    //     }
    //     if(dp[i][j] != -1) return dp[i][j];
    //     if(s.charAt(i) == t.charAt(j)){
    //         return 1 + helper(i-1, j-1, s, t, dp);
    //     }
    //     int left = 0 + helper(i-1, j, s, t, dp);
    //     int right = 0 + helper(i, j-1, s, t, dp);
    //     return dp[i][j] = Math.max(left, right);
    // }
    public int longestCommonSubsequence(String text1, String text2) {
        // int p1 = text1.length(), p2 = text2.length();
        // int[][] dp = new int[p1][p2];
        // for(int i = 0; i<p1; i++){
        //     for(int j=0; j<p2; j++){
        //         dp[i][j] = -1;
        //     }
        // }
        // int ans = helper(p1-1, p2-1, text1, text2,dp);
        // return ans;
        int len1 = text1.length();
        int len2 = text2.length();
        int[][] dp = new int[len1+1][len2+1];
        char[] str1 = text1.toCharArray();
        char[] str2 = text2.toCharArray();
        for(int i=1; i<=len1; i++){
            for(int j=1; j<=len2; j++){
                if(str1[i-1] == str2[j-1]){
                    dp[i][j] = dp[i-1][j-1] + 1;
                }
                else{
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        return dp[len1][len2];
    }
}