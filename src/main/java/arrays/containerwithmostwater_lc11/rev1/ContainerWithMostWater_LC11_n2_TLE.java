/*
 * ContainerWithMostWater_LC11.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.containerwithmostwater_lc11.rev1;

/**
 * @author aftabhassan
 * 
 * https://leetcode.com/problems/container-with-most-water/
 *
 */
public class ContainerWithMostWater_LC11_n2_TLE {
    public static void main( String[] args ) {
//        int[] a = {2, 3, 4, 2, 2, 2, 3, 2};
        int[] a = {5, 10, 1};
        
        ContainerWithMostWater_LC11_n2_TLE obj = new ContainerWithMostWater_LC11_n2_TLE();
        System.out.println( obj.maxArea( a ) );
    }
    
    public int maxArea(int[] a) {
        int maxArea = 0;
        
        for(int i = 0;i<a.length;i++)
        {
            for(int j = i+1;j<a.length;j++)
            {
                System.out.println( "(" + i +"," + j + ") == " + Math.min( a[i], a[j] ) * (j-i) );
                maxArea = Math.max( maxArea, Math.min( a[i], a[j] ) * (j-i) );
            }
        }
        
        return maxArea;
    }
}
