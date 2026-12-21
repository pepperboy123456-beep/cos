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
package dynamicprogramming.uniquepaths_lc62;

/**
 * @author aftabhassan
 *
 */
public class IterativeDP {
    public static void main(String[] args) {
        IterativeDP obj = new IterativeDP();
        
        System.out.println(obj.uniquePaths(1, 2));
    }
    
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        
        dp[0][0] = 1;
        
        for(int i = 0;i<m;i++)
            dp[i][0] = 1;
        
        for(int j = 0;j<n;j++)
            dp[0][j] = 1;
        
        for(int i = 1;i<m;i++)
        {
            for(int j = 1;j<n;j++)
            {
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
        
        return dp[m-1][n-1];
    }
}
