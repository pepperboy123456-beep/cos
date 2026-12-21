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
package dynamicprogramming.minimumpathsum_lc64.rev1;

/**
 * @author aftabhassan
 *
 */
public class Iterative2 {
    public static void main(String[] args) {
        int[][] a = {{1,2},{1,1}};
        
        Iterative2 obj = new Iterative2();
        
        System.out.println(obj.minPathSum(a));
    }
    
    public int minPathSum(int[][] grid) {
        
        int m = grid.length;
        int n = grid[0].length;
        
        int[][] dp = new int[m][n];
        
        dp[0][0] = grid[0][0];
        
        for(int i = 1;i<m;i++)
           dp[i][0] = dp[i-1][0] + grid[i][0];
        
        for(int j = 1;j<n;j++)
            dp[0][j] = dp[0][j-1] + grid[0][j];
        
        for(int i =1;i<m;i++)
        {
            for(int j = 1;j<n;j++)
            {
                dp[i][j] = Math.min(dp[i-1][j], dp[i][j-1]) + grid[i][j];
            }
        }
        
        return dp[m-1][n-1];
    }
    
}
