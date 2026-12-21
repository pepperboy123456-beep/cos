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
package dynamicprogramming.longestcommonsubsequence;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        String a = "abcdaf";
        String b = "acbcf";
        System.out.println(obj.longestCommonSubsequence(a, b));
    }
    
    public int longestCommonSubsequence(String a, String b)
    {   
        int[][] dp = new int[a.length()][b.length()];
        int max = 0;
        
        for(int i = 0;i<a.length();i++)
        {
            for(int j = 0;j<b.length();j++)
            {
                if(a.charAt(i) == b.charAt(j))
                    dp[i][j] = dp[i-1][j-1] + 1;
                else
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                
                max = Math.max(max, dp[i][j]);
            }
        }
        
        return max;
    }
}
