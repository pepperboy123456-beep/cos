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
public class Solution {
    
    public static void main(String[] args) {
//        /*
//         *  1 - 0 - 0 - 0 - 1
//            |   |   |   |   |
//            0 - 0 - 0 - 0 - 0
//            |   |   |   |   |
//            0 - 0 - 1 - 0 - 0
//         */
//        int[][] a = { {1, 0, 0, 0, 1}, {0, 0, 0, 0, 0}, {0, 0, 1, 0, 0} };
        
        /*
         *  1 - 0 - 1
            |   |   |
            0 - 0 - 0
            |   |   |
            1 - 0 - 0
         */
        int[][] a = { {1, 0, 1}, {0, 0, 0}, {1, 0, 0} };
        
        Solution obj = new Solution();
        
        System.out.println(obj.minTotalDistance(a));
    }
    
    public int minTotalDistance(int[][] grid) {
        int output = 0;
        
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
        
        int rowMedianIndex = getMedianIndex(rows);
        for(int i = 0;i<rows.size();i++)
        {
            output += Math.abs(rows.get(i)-rows.get(rowMedianIndex));
        }
        
        Collections.sort(cols);
        int colMedianIndex = getMedianIndex(cols);
        for(int i = 0;i<cols.size();i++)
        {
            output += Math.abs(cols.get(i)-cols.get(colMedianIndex));
        }
        
        return output;
    }
    
    public int getMedianIndex(ArrayList<Integer> al)
    {
//        if(al.size()%2 == 0)
//            return al.size()/2 - 1;
        return al.size()/2;
    }
}
