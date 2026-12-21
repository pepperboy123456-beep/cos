/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package matrix.bestmeetingpoint_lc296.rev1.attempt1;

import java.util.ArrayList;
import java.util.Collections;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    public static void main(String[] args) {
//        /*
//         *  1 - 0 - 0 - 0 - 1
//            |   |   |   |   |
//            0 - 0 - 0 - 0 - 0
//            |   |   |   |   |
//            0 - 0 - 1 - 0 - 0
//         */
        int[][] a = { {1, 0, 0, 0, 1}, {0, 0, 0, 0, 0}, {0, 0, 1, 0, 0} };
        
        /*
         *  1 - 0 - 1
            |   |   |
            0 - 0 - 0
            |   |   |
            1 - 0 - 0
         */
//        int[][] a = { {1, 0, 1}, {0, 0, 0}, {1, 0, 0} };

        /*
         *  1 
            |
            1 
         */
//        int[][] a = { {1}, {1} };
        
        Practice obj = new Practice();
        
        System.out.println(obj.minTotalDistance(a));
    }
    
    public int minTotalDistance(int[][] grid) {
        if(grid == null || grid.length == 0)
            return Integer.MAX_VALUE;
        
        ArrayList<Integer> rows = new ArrayList<>();
        ArrayList<Integer> cols = new ArrayList<>();
        for(int i = 0;i<grid.length;i++)
        {
            for(int j = 0;j<grid[0].length;j++)
            {
                if(grid[i][j] == 1)
                {
                    rows.add(i);
                    cols.add(j);
                }
            }
        }
        
        int rowMedianIndex = findMedianIndex(rows);
        Collections.sort(cols);
        int columnMedianIndex = findMedianIndex(cols);
        
        int output = 0;
        for(int i = 0;i<grid.length;i++)
        {
            for(int j = 0;j<grid[0].length;j++)
            {
                if(grid[i][j] == 1)
                {
                    output += Math.abs(i-rows.get(rowMedianIndex));
                    output += Math.abs(j-cols.get(columnMedianIndex));
                }
            }
        }
        
        return output;
    }
    
    public int findMedianIndex(ArrayList<Integer> al)
    {
        return (al.size()-1)/2;
    }    
}
