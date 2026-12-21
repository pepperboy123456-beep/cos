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
package dynamicprogramming.longestlineofconsecutiveoneinmatrix_lc562.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        int[][] a = {{0,1,1,0},
                     {0,1,1,0},
                     {0,0,0,1}};
//        int[][] a = {{1}};
        
        Practice2 obj = new Practice2();
        System.out.println(obj.longestLine(a));
    }
    
    public int longestLine(int[][] a) {
        
        if(a==null || a.length == 0 || a[0].length==0)
            return 0;
        
        int left = 0;
        int up = 0;
        int diagonal = 0;
        int revDiagonal = 0;
        
        int max = 0;
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                if(a[i][j] == 0)
                {                    
                    left = 0;
                    up = 0;
                    diagonal = 0;
                    revDiagonal = 0;
                    continue;
                }
                                    
                // check row
                if(i-1 >= 0)
                    up += 1;

                // check col
                if(j-1 >= 0)
                    left += 1;

                // check diagonal
                // /
                if(i-1 >=0 && j+1<a[0].length)
                    diagonal += 1;

                // check anti-diagonal
                // \
                if(i-1 >=0 && j-1>=0)
                    revDiagonal += 1;

                max = max(max, left, up, diagonal, revDiagonal);
            }
        }
        
        return max;
    }
    
    public int max(int a, int b, int c, int d, int e)
    {
        int[] arr = new int[5];
        arr[0] = a;
        arr[1] = b;
        arr[2] = c;
        arr[3] = d;
        arr[4] = e;
        Arrays.sort(arr);
        return arr[arr.length-1];
    }
}
