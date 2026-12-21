/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.editdistance_lc72;

/**
 * @author aftabhassan
 *
 */
public class IterativeDP_DoesNotWorkForAllCases_ButNotBad {
    public static void main(String[] args) {
        IterativeDP_DoesNotWorkForAllCases_ButNotBad obj = new IterativeDP_DoesNotWorkForAllCases_ButNotBad();
        
        String word1 = "word1";
        String word2 = "wre2b";
        System.out.println(obj.minDistance(word1, word2));
    }
    
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];
        
        if(word1.length()==0 && word2.length()==0)
            return 0;
        if(word1.length() == 0)
            return word2.length();
        if(word2.length() == 0)
            return word1.length();
        
        for(int i = 0;i<word1.length();i++)
        {
            for(int j = 0;j<word2.length();j++)
            {
                if(word1.charAt(i) == word2.charAt(j))
                    dp[i][j] = ((i-1)>=0 && (j-1)>=0)?dp[i-1][j-1]:0;
                else
                {
                    int update = (((i-1)>=0 && (j-1)>=0)?dp[i-1][j-1]:0)+1;
                    int insert = ((i-1)>=0?dp[i-1][j]:0)+1;
                    int delete = ((j-1)>=0?dp[i][j-1]:0)+1;
                    dp[i][j] = Math.min(insert, Math.min(update, delete));
                }
            }
        }
        
        return dp[word1.length()-1][word2.length()-1];
    }
}

/*
class Solution { 
public:
    int minDistance(string word1, string word2) { 
        int m = word1.length(), n = word2.length();
        vector<vector<int> > dp(m + 1, vector<int> (n + 1, 0));
        for (int i = 1; i <= m; i++)
            dp[i][0] = i;
        for (int j = 1; j <= n; j++)
            dp[0][j] = j;  
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1[i - 1] == word2[j - 1]) 
                    dp[i][j] = dp[i - 1][j - 1];
                else dp[i][j] = min(dp[i - 1][j - 1] + 1, min(dp[i][j - 1] + 1, dp[i - 1][j] + 1));
            }
        }
        return dp[m][n];
    }
};
*/
