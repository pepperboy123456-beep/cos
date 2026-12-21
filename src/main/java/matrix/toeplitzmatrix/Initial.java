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
package matrix.toeplitzmatrix;

/**
 * @author aftabhassan
 *
 */
public class Initial {
    public static void main(String[] args) {
//        int[][] a = {{1, 2, 3, 4, 5},
//                     {6, 1, 2, 3, 4},
//                     {7, 6, 1, 2, 3},
//                     {8, 7, 6, 1, 2},
//                     {9, 8, 7, 6, 1}};
        
//        int[][] a = {{ 6, 7, 8, 9 },
//                     { 4, 6, 7, 8 },
//                     { 1, 4, 6, 7 },
//                     { 0, 1, 4, 6 },
//                     { 2, 0, 1, 4 }};
        
//        int[][] a = {{ 6, 3, 8},
//                     { 4, 9, 7},
//                     { 1, 4, 6}};
        
//        int[][] a = {{ 6, 3, 8}};
        
        int[][] a = {{ 6 }, { 3 }, { 8 }};
        
        Initial obj = new Initial();
        
        System.out.println(obj.detectToeplitzMatrix(a));
    }
    
    public boolean detectToeplitzMatrix(int[][] a)
    {
        for(int i = 0;i<a.length;i++)
        {
            if(!detectToeplitzMatrix(a, i, 0))
                return false;
        }
        
        for(int j = 0;j<a[0].length;j++)
        {
            if(!detectToeplitzMatrix(a, 0, j))
                return false;
        }
        
        return true;
    }
    public boolean detectToeplitzMatrix(int[][] a, int i, int j)
    {
        int val = a[i][j];
        for(int x = i, y = j;x<a.length&&y<a[0].length;x++,y++)
        {
            if(a[x][y] != val)
                return false;
        }
        return true;
    }
}
