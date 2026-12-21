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
package dynamicprogramming.knapsacktr1;

/**
 * @author aftabhassan
 *
 */
public class DP {
    public static void main(String[] args) {
        DP obj = new DP();
        
        int n = 7;
        int[] w = {1, 3, 4, 5};
        int[] b = {1, 4, 5, 7};
        System.out.println(obj.maxValKnapSack(n, w, b));
    }
    
    public int maxValKnapSack(int n, int[] w, int[] b)
    {
        int[][] dp = new int[w.length+1][n+1];
        
        for(int i = 0;i<=w.length;i++)
            dp[i][0] = 0;
        
        for(int j = 0;j<=n;j++)
            dp[0][j] = 0;
        
        for(int i = 1;i<=w.length;i++)
        {
            for(int j = 1;j<=n;j++)
            {
                if(j-w[i-1] >= 0)
                    dp[i][j] = Math.max(dp[i][j], dp[i][j-w[i-1]] + b[i-1]);
            }
        }
        
        return dp[w.length][b.length];
    }
}
