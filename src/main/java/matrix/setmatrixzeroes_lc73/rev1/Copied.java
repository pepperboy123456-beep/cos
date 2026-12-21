/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package matrix.setmatrixzeroes_lc73.rev1;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main(String[] args) {
//        int[][] a = { {0,1,1,1}, {1,1,1,1} , {1,1,1,1} };
        int[][] a = { {1,0,1,1}, {1,1,0,1}, {1,0,1,1}, {1,1,1,1} };
        
        Copied obj = new Copied();
        
        obj.setZeroes(a);
        
        obj.print(a);
    }
    
    public void setZeroes(int[][] matrix) {
        
        int col0 = 1, rows = matrix.length, cols = matrix[0].length;

        for (int i = 0; i < rows; i++) {
            if (matrix[i][0] == 0) col0 = 0;
            for (int j = 1; j < cols; j++)
                if (matrix[i][j] == 0)
                    matrix[i][0] = matrix[0][j] = 0;
        }

        for (int i = rows - 1; i >= 0; i--) {
            for (int j = cols - 1; j >= 1; j--)
                if (matrix[i][0] == 0 || matrix[0][j] == 0)
                    matrix[i][j] = 0;
            if (col0 == 0) matrix[i][0] = 0;
        }
    }
    
    public void print(int[][] a){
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
