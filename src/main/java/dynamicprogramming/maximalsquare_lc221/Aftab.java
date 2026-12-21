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
public class Aftab {
    public static void main(String[] args) {
//        ["10100","10111","11111","10010"]
        
//        char[][] matrix = { {'1','0','1','0','0'}, {'1','0','1','1','1'}, {'1','1','1','1','1'}, {'1','0','0','1','0'} };
        char[][] matrix = { {'1'} };
        
        Aftab obj = new Aftab();
        
        System.out.println(obj.maximalSquare(matrix));
    }
    
    public int maximalSquare(char[][] matrix) {
        
        if(matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return 0;
        
        int[][] temp = new int[matrix.length][matrix[0].length];
        int output = 0;
        
        for(int i = 0;i<matrix.length;i++)
        {
            temp[i][0] = Character.getNumericValue(matrix[i][0]);
            output = Math.max(output, temp[i][0]);
        }
            
        for(int i = 0;i<matrix[0].length;i++)
        {
            temp[0][i] = Character.getNumericValue(matrix[0][i]);
            output = Math.max(output, temp[0][i]);
        }
            
        for(int i = 1;i<matrix.length;i++)
        {
            for(int j = 1;j<matrix[0].length;j++)
            {
                if(matrix[i][j] == '1')
                {
                    temp[i][j] = min(temp[i][j - 1], temp[i - 1][j], temp[i - 1][j - 1]) + 1;
                    output = Math.max(output, temp[i][j]);
                }
                else
                    temp[i][j] = 0;
            }
        }
        
        return output*output;
    }
  
    public int min(int a, int b, int c)
    {
        return a<b?((a<c)?a:c):((b<c)?b:c);
    }
}
