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

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class AftabBFS {
    public static void main(String[] args) {
        AftabBFS obj = new AftabBFS();
        
        int[][] matrix = { {0, 0, 0},
                {0, 1, 0},
                {1, 1, 1}};
//        int[][] matrix = { {0, 1, 0, 1, 1},
//                {1, 1, 0, 0, 1},
//                {0, 0, 0, 1, 0},
//                {1, 0, 1, 1, 1},
//                {1, 0, 0, 0, 1},
//                };
        int[][] output = obj.updateMatrix(matrix);
        
        obj.print(output);
    }
    
    public int[][] updateMatrix(int[][] matrix) {
        
        Queue<int[]> toDo = new LinkedList<>();
        int[][] output = new int[matrix.length][matrix[0].length];
        for(int i = 0;i<output.length;i++)
        {
            for(int j = 0;j<output[0].length;j++)
            {
                if(matrix[i][j] == 0)
                {
                    output[i][j] = 0;
                    toDo.add(new int[]{i, j});
                }
                    
                else
                    output[i][j] = Integer.MAX_VALUE;
            }
        }
        
        updateMatrixHelper(output, toDo);
        return output;
    }
    
    public void updateMatrixHelper(int[][] output, Queue<int[]> toDo) {
        while(toDo.size() > 0)
        {
            int[] current = toDo.poll();
            int i = current[0], j = current[1];
         
            // left
            if(isValid(output, i, j-1))
            {
                output[i][j-1] = output[i][j] + 1;
                toDo.add(new int[]{i, j-1});
            }
            
            // right
            if(isValid(output, i, j+1))
            {
                output[i][j+1] = output[i][j] + 1;
                toDo.add(new int[]{i, j+1});
            }
            
            // up
            if(isValid(output, i-1, j))
            {
                output[i-1][j] = output[i][j] + 1;
                toDo.add(new int[]{i-1, j});
            }
            
            // down
            if(isValid(output, i+1, j))
            {
                output[i+1][j] = output[i][j] + 1;
                toDo.add(new int[]{i+1, j});
            }
        }
        
    }
    
    public boolean isValid(int[][] output, int i, int j)
    {
        if(i >= 0 && i < output.length && j >= 0 && j < output[0].length && output[i][j] == Integer.MAX_VALUE)
            return true;
        return false;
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
