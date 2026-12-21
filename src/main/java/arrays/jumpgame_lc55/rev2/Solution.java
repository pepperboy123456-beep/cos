/*
 * Brute.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.jumpgame_lc55.rev2;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main( String[] args ) {
        Solution obj = new Solution();
        
//        int[] a = {2, 0, 0};
        int[] a = {2,3,1,1,4};
//        int[] a = {100, 100, 100, 100, 100};
        System.out.println( obj.canJump( a ) );
    }
    
//    [2,3,1,1,4]
    /*
     * If you can get to the bridge, there is always a next bridge
     * But the problem is, if you can't get to the bridge at all, then you don't get a connection
     */
    public boolean canJump(int[] a) {
        
        int maxReachableIndex = 0;
        for(int i = 0;i<a.length;i++)
        {
            if(maxReachableIndex < i)
                return false;
            
            maxReachableIndex = Math.max( maxReachableIndex, i + a[i] );
        }
     
        return true;
    }
}
