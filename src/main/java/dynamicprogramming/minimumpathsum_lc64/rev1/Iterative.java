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
public class Iterative {
    public static void main(String[] args) {
        int[][] a = {{1,2},{1,1}};
        
        Iterative obj = new Iterative();
        
        System.out.println(obj.minPathSum(a));
    }
    
    public int minPathSum(int[][] grid) {
        
        int[][] dp = new int[grid.length][grid[0].length];
        
        for(int i = 0;i<grid.length;i++)
        {
            for(int j = 0;j<grid[0].length;j++)
            {
//                dp[i][j] = Math.min(( (i-1)>=0)?dp[i-1][j]+grid[i][j]:Integer.MAX_VALUE, ((j-1)>=0)?dp[i][j-1]+grid[i][j]:0);
                int up = ((i-1)>=0)?dp[i-1][j]:Integer.MAX_VALUE;
                int left = ((j-1)>=0)?dp[i][j-1]:Integer.MAX_VALUE;
                int min = Math.min(up, left);
                if(min == Integer.MAX_VALUE)
                   min = 0;
                dp[i][j] = min + grid[i][j];
            }
        }
        
        return dp[grid.length-1][grid[0].length-1];
    }
    
}
