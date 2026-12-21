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
package matrix.zeroonematrix_lc542.rev1;

/**
 * @author aftabhassan
 *
 */
public class AftabDFS_TLE {
    public static void main(String[] args) {
        AftabDFS_TLE obj = new AftabDFS_TLE();
        
//        int[][] matrix = { {0, 0, 0},
//                {0, 1, 0},
//                {1, 1, 1}};
        int[][] matrix = { {0, 1, 0, 1, 1},
                {1, 1, 0, 0, 1},
                {0, 0, 0, 1, 0},
                {1, 0, 1, 1, 1},
                {1, 0, 0, 0, 1},
                };
        int[][] output = obj.updateMatrix(matrix);
        
        obj.print(output);
    }
    
    public int[][] updateMatrix(int[][] matrix) {
        
        int[][] output = new int[matrix.length][matrix[0].length];
        for(int i = 0;i<output.length;i++)
        {
            for(int j = 0;j<output[0].length;j++)
            {
                if(matrix[i][j] == 0)
                    output[i][j] = 0;
                else
                    output[i][j] = Integer.MAX_VALUE;
            }
        }
        
        for(int i = 0;i<output.length;i++)
        {
            for(int j = 0;j<output[0].length;j++)
            {
                if(matrix[i][j] == 0)
                {
                    boolean[][] visited = new boolean[matrix.length][matrix[0].length];
                    updateMatrixHelper(matrix, output, i, j, visited);
                }
            }
        }
        
        return output;
    }
    
    public void updateMatrixHelper(int[][] matrix, int[][] output, int i, int j, boolean[][] visited) {
     
        visited[i][j] = true;
        
        // left
        if(j-1 >= 0 && !visited[i][j-1])
        {
            output[i][j-1] = Math.min(output[i][j-1], output[i][j]+1);
            updateMatrixHelper(matrix, output, i, j-1, visited);
        }
            
        // right
        if(j+1 < matrix[0].length && !visited[i][j+1])
        {
            output[i][j+1] = Math.min(output[i][j+1], output[i][j]+1);
            updateMatrixHelper(matrix, output, i, j+1, visited);
        }
           
        // up
        if(i-1 >= 0 && !visited[i-1][j])
        {
            output[i-1][j] = Math.min(output[i-1][j], output[i][j]+1);
            updateMatrixHelper(matrix, output, i-1, j, visited);
        }
            
        // down
        if(i+1 < matrix.length && !visited[i+1][j])
        {
            output[i+1][j] = Math.min(output[i+1][j], output[i][j]+1);
            updateMatrixHelper(matrix, output, i+1, j, visited);
        }
        
        visited[i][j] = false;
    }
    
    public void print(int[][] a)
    {
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
