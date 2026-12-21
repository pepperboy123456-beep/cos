/*
 * WaterHolder.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.trappingrainwater_lc42.rev1;

/**
 * @author aftabhassan
 *
 *https://leetcode.com/problems/trapping-rain-water/
 *Find the sigma of water that can be held in all holes
 *
 *README aftab:
 *As you are traversing, each side holds the maximum till their respective side.
 *Filling water is guided by the minimum of the maximums of both sides.
 *If you compare the maximums of the two sides, and find that say, leftMax is smaller than the rightMax, then you
 *can immediately, say that the water there is guided by the leftMax. You may find a higher element that is a 
 *rightMax, but already leftMax < rightMax, even if you find a higher rightMax, it will still be smaller than leftMax
 *and, as we already said, the water is guided by the minimum of both maximums, so you can immediately,
 *fix the amount of water possible here.  
 *
 */
public class TrappingRainWater_LC42_SpaceOptimized {
    public static void main( String[] args ) {
        TrappingRainWater_LC42_SpaceOptimized obj = new TrappingRainWater_LC42_SpaceOptimized();
        int[] a = {2, 5, 1, 3, 6, 3, 11, 9, 10, 6, 7, 8, 3, 2, 4};
        System.out.println( obj.trap( a ) );
    }
    
    public int trap(int[] a){
       int water = 0;
        
       int i = 0;
       int j = a.length-1;
       int leftMax = Integer.MIN_VALUE;
       int rightMax = Integer.MIN_VALUE;
       while( i <= j )
       {
           /* so both leftMax and rightMax hold the maximum from their respective sides */
           leftMax = Math.max( leftMax, a[i] );
           rightMax = Math.max( rightMax, a[j] );
           
           /* basically a Math.min operation 
            * We need this, because it is the min (among the maxs) that defined the amount of water that can be held */
           if(leftMax < rightMax)
           {
               water += leftMax-a[i];
               i++;
           }
           else
           {
               water += rightMax-a[j];
               j--;
           }
       }
       
       return water; 
    }
}
