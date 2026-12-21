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
public class Copied {
    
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
        
        Copied obj = new Copied();
        
        System.out.println(obj.minTotalDistance(a));
    }
    
    public int minTotalDistance(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
     
        ArrayList<Integer> cols = new ArrayList<Integer>();
        ArrayList<Integer> rows = new ArrayList<Integer>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
               if(grid[i][j]==1){
                   cols.add(j);
                   rows.add(i);
               }
            }
        }
     
        int sum=0;
     
        for(Integer i: rows){
            sum += Math.abs(i - rows.get(rows.size()/2));    
        }
     
        Collections.sort(cols);
     
        for(Integer i: cols){
            sum+= Math.abs(i-cols.get(cols.size()/2));
        }
     
        return sum;
    }
}
