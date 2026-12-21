/*
 * SolutionClusterBased.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package intervals.minimumnumberofarrowstoburstballoons_lc452.rev0;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main( String[] args ) {
        
//        int[][] points = {{3,9},{7,12},{3,8},{6,8},{9,10},{2,9},{0,9},{3,9},{0,6},{2,8}};
//        int[][] points = { {0, 6}, {6, 10}, {0, 5}, {5, 10}, {0, 4}, {4, 10}, {0,3}, {3,10} };
        int[][] points = { {1,6}, {6,12}, {1,5}, {1,4}, {1,3}, {1,2}, {1,1}, {7,13} };
        
        Solution obj = new Solution();
        System.out.println( obj.findMinArrowShots( points ) );
    }
    
    public int findMinArrowShots(int[][] points) {
        
        if(points == null || points.length == 0 || points[0].length == 0)
            return 0;
        
        int count = 1;
        
        Arrays.sort(points, new Comparator<int[]>() {
            public int compare(int[] a1, int[] a2)
            {
                return a1[0]-a2[0];
            }
        });
        
        int max = Integer.MAX_VALUE;
        for(int i = 0;i<points.length;i++)
        {
            if(points[i][0] <= max)
                max = Math.min(max, points[i][1]);
            
            else
            {
                count++;
                max = points[i][1];
            }
        }
        
        return count;
    }
}
