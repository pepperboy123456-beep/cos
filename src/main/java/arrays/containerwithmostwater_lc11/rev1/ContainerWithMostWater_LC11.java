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
 *https://leetcode.com/problems/container-with-most-water/
 *
 *Whatever is smaller, is the one that is holding you back, and diminishing the maxArea, so get rid of it
 *by advancing the pointer
 *
 *AFTAB README : I am thinking about the case a[i]==a[j], where I advance both pointers.
 *In {2, 10, 1, 2};, since 2==2, I advance both pointers.
 *And my question was that, for 10, having 2 is more beneficial than having 1.
 *
 *But the reason this works is that, assume we moved only pointer. So, it's now 10 and 2, but
 *it can only use Math.min(10, 2) which is 2. But the earlier one when the pointers were at 2 and 2, had an
 *additional width, 2*3, as compared to (10,2) which is only 2*2. So, anyways 6 is registered, and the task is
 *to beat 6 which is not possible.  
 */
public class ContainerWithMostWater_LC11 {
    public static void main( String[] args ) {
//        int[] a = {2, 3, 4, 2, 2, 2, 3, 2};
//        int[] a = {5, 10, 1};
        int[] a = {2, 10, 1, 2};
        
        ContainerWithMostWater_LC11 obj = new ContainerWithMostWater_LC11();
        System.out.println( obj.maxArea( a ) );
    }
    
    public int maxArea(int[] a) {
        int maxArea = 0;
        
        int i = 0;
        int j = a.length-1;
        
        while(i < j)
        {
            maxArea = Math.max( maxArea, Math.min( a[i], a[j]) * (j-i) );
            
            if(a[i] < a[j])
                i++;
            else if(a[j] < a[i])
                j--;
            else
            {
                i++;
                j--;
            }
        }
        
        return maxArea;
    }
}
