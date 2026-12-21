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
package intervals.minimumnumberofarrowstoburstballoons_lc452.rev0;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main( String[] args ) {
        Copied obj = new Copied();
//        int[][] points = { {10,16}, {2,8}, {1,6}, {7,12} };
        int[][] points = { {1,5}, {2,6}, {7,9}, {8,10} };
        
        System.out.println( obj.findMinArrowShots( points ) );
    }
    
    public int findMinArrowShots(int[][] points) {
        if(points==null || points.length==0 || points[0].length==0) return 0;
        Arrays.sort(points, new Comparator<int[]>() {
                public int compare(int[] a, int[] b) {
                        if(a[0]==b[0]) return a[1]-b[1];
                        else return a[0]-b[0];
                }
        });
        
        int minArrows = 1;
        int arrowLimit = points[0][1];
        for(int i=1;i<points.length;i++) {
                int[] baloon = points[i];
                if(baloon[0]<=arrowLimit) {
                        arrowLimit=Math.min(arrowLimit, baloon[1]);
                } else {
                        minArrows++;
                        arrowLimit=baloon[1];
                }
        }
        return minArrows;
}
}
