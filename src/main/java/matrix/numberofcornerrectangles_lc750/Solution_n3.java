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
public class Solution_n3 {
    public static void main(String[] args) {
        //      int[][] a = {{1, 0, 0, 1, 0},
        //      {0, 0, 1, 0, 1},
        //      {0, 0, 0, 1, 0},
        //      {1, 0, 1, 0, 1}};
        
        int[][] a = {{1, 1, 1},
              {1, 1, 1},
              {1, 1, 1}}; 
         
        Solution_n3 obj = new Solution_n3();
        
        System.out.println(obj.countCornerRectangles(a));
    }
    
    // http://www.geeksforgeeks.org/number-rectangles-nm-grid/
    // http://www.geeksforgeeks.org/find-rectangle-binary-matrix-corners-1/
    public int countCornerRectangles(int[][] a) {
        
        int count = 0;
        for(int i = 0;i<a.length-1;i++)
        {
            for(int j = i+1;j<a.length;j++)
            {
                int countForEveryPairOfRows = 0;
                for(int k = 0;k<a[0].length;k++)
                {
                    if(a[i][k] == 1 && a[j][k] == 1)
                        countForEveryPairOfRows++;
                }
                if(countForEveryPairOfRows > 0)
                    count += (countForEveryPairOfRows*(countForEveryPairOfRows-1))/2;
            }
        }
        
        return count;                
    }
}
