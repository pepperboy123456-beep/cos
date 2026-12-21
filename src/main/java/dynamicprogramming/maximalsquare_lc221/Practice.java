/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.maximalsquare_lc221;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
//        ["10100","10111","11111","10010"]
        
        char[][] matrix = { {'1','0','1','0','0'}, {'1','0','1','1','1'}, {'1','1','1','1','1'}, {'1','0','0','1','0'} };
//        char[][] matrix = { {'1'} };
        
        Practice obj = new Practice();
        
        System.out.println(obj.maximalSquare(matrix));
    }
    
    public int maximalSquare(char[][] matrix) {
        
        int output = 0;
        
        if(matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return 0;
        
        int[][] dp = new int[matrix.length][matrix[0].length];
        
        for(int i = 0;i<matrix.length;i++)
        {
            dp[i][0] = matrix[i][0]-'0';
            output = Math.max(output, dp[i][0]);
        }
         
        for(int j = 0;j<matrix[0].length;j++)
        {
            dp[0][j] = matrix[0][j]-'0';
            output = Math.max(output, dp[0][j]);
        }
        
        for(int i = 1;i<matrix.length;i++)
        {
            for(int j = 1;j<matrix[0].length;j++)
            {
                if(matrix[i][j] == '1')
                {
                    dp[i][j] = Math.min(dp[i-1][j-1], Math.min(dp[i-1][j], dp[i][j-1])) + 1;
                    output = Math.max(output, dp[i][j]);
                }
            }
        }
        
        return output*output;
    }  
}
