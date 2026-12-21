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
package matrix.numberofcornerrectangles_lc750;

/**
 * @author aftabhassan
 *
 */
public class BruteForce_n4 {
    public static void main(String[] args) {
//        int[][] a = {{1, 0, 0, 1, 0},
//                     {0, 0, 1, 0, 1},
//                     {0, 0, 0, 1, 0},
//                     {1, 0, 1, 0, 1}};
        
        int[][] a = {{1, 1, 1},
                     {1, 1, 1},
                     {1, 1, 1}}; 
                
        BruteForce_n4 obj = new BruteForce_n4();
        
        System.out.println(obj.countCornerRectangles(a));
    }
    
    // http://www.geeksforgeeks.org/number-rectangles-nm-grid/
    // http://www.geeksforgeeks.org/find-rectangle-binary-matrix-corners-1/
    public int countCornerRectangles(int[][] a) {
        int count = 0;
        
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                if(a[i][j] == 0)
                    continue;
                
                for(int ni = i-1; ni>=0; ni--)
                {
                    for(int nwj = j-1; nwj>=0; nwj--)
                    {
                        if(a[ni][j] == 1 && a[ni][nwj] == 1 && a[i][nwj] == 1)
                        {
                            count++;
                        }                        
                    }
                }
            }
        }
        
        return count;                
    }
}
