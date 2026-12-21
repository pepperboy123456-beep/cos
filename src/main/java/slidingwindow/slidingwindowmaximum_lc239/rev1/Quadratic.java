/*
 * SlidingWindowMaximum.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package slidingwindow.slidingwindowmaximum_lc239.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 *https://leetcode.com/problems/sliding-window-maximum/
 */
public class Quadratic {

    /**
     * @param args
     */
    public static void main( String[] args ) {
        // TODO Auto-generated method stub
        int[] a = {1,3,-1,-3,5,3,6,7};
//        int[] a = {0,1,2,3,4,5,7};
        int k = 3;
        
        Quadratic obj = new Quadratic();
        obj.print( obj.maxSlidingWindow( a, k ) );
    }

    public int[] maxSlidingWindow(int[] a, int k) {
        int[] output = new int[a.length-k+1];
        int o = 0;
        int i = 0;

        output[o++] = findHighestInRange( Arrays.copyOfRange( a, 0, k ) );
        
        i = k;
        while( i < a.length )
        {
            output[o++] = findHighestInRange( Arrays.copyOfRange( a, i-k+1, i+1 ) );
            i++;
        }
        
        return output;
    }
    
    public int findHighestInRange(int[] a)
    {
        int max = a[0];
        for(int i = 1;i<a.length;i++)
            max = Math.max( max, a[i] );
        return max;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " " );
    }
}
