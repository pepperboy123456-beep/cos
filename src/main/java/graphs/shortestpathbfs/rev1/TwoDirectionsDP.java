/*
 * TwoDirectionsDP.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.shortestpathbfs.rev1;

/**
 * @author aftabhassan
 *
 */
public class TwoDirectionsDP {
    public static void main(String[] args) {
        int[][] a = new int[3][3];
        
        TwoDirectionsDP obj = new TwoDirectionsDP();
        
        System.out.println(obj.findWays2directionsDP_NO_RECURSION(a));
    }
    
    public int findWays2directionsDP_NO_RECURSION( int[][] a ) {
        int[][] DPTable = new int[a.length][a[0].length];

        for ( int i = 0; i < DPTable.length; i++ )
            DPTable[i][0] = 1;
        for ( int j = 0; j < DPTable.length; j++ )
            DPTable[0][j] = 1;
        for ( int i = 1; i < DPTable.length; i++ ) {
            for ( int j = 1; j < DPTable[0].length; j++ ) {
                DPTable[i][j] = DPTable[i - 1][j] + DPTable[i][j - 1];
            }
        }

        return DPTable[a.length - 1][a[0].length - 1];
    }
}
