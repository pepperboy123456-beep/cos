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

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class SolutionClusterBased_WrongAnswer {
    public static void main( String[] args ) {
        SolutionClusterBased_WrongAnswer obj = new SolutionClusterBased_WrongAnswer();
//        int[][] points = {{3,9},{7,12},{3,8},{6,8},{9,10},{2,9},{0,9},{3,9},{0,6},{2,8}};
//        int[][] points = { {0, 6}, {6, 10}, {0, 5}, {5, 10}, {0, 4}, {4, 10}, {0,3}, {3,10} };
        int[][] points = { {0, 5}, {4, 9}, {0, 3}, {8, 10} };
        
        System.out.println( obj.findMinArrowShots( points ) );
    }
    
    public int findMinArrowShots(int[][] points) {
        
        ArrayList<int[]> clusters = new ArrayList<>();
        if( points == null || points.length == 0 )
            return 0;
        
        clusters.add( new int[]{points[0][0], points[0][1]} );
        
        for(int i = 1;i<points.length;i++)
        {
            boolean partOfAnotherCluster = false;
            for(int j = 0;j<clusters.size();j++)
            {
                if ( clusters.get( j )[0] <= points[i][0] && clusters.get( j )[1] >= points[i][0]
                     || points[i][0] <= clusters.get( j )[0] && points[i][1] >= clusters.get( j )[0]
                     || clusters.get( j )[0] >= points[i][0] && clusters.get( j )[0] <= points[i][1]
                     || points[i][0] >= clusters.get( j )[0] && points[i][0] <= clusters.get( j )[1]
                     || clusters.get( j )[0] <= points[i][0] && clusters.get( j )[1] >= points[i][1]
                     || points[i][0] <= clusters.get( j )[0] && points[i][1] >= clusters.get( j )[1]

                )
                {
                    clusters.get( j )[0] = Math.max( clusters.get( j )[0], points[i][0] );
                    clusters.get( j )[1] = Math.min( clusters.get( j )[1], points[i][1] );
                    partOfAnotherCluster = true;
                    break;
                }
            }
            
            if(!partOfAnotherCluster)
                clusters.add( new int[]{points[i][0], points[i][1]} );
        }
        
        return clusters.size();
    }
}
