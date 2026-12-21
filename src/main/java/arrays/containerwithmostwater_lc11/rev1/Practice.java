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
public class Practice {
    public static void main( String[] args ) {
//        int[] a = {2, 3, 4, 2, 2, 2, 3, 2};
        int[] a = {5, 10, 1};
        
        Practice obj = new Practice();
        System.out.println( obj.maxArea( a ) );
    }
    
    public int maxArea(int[] a) {
        int output = 0;
        
        int low = 0;
        int high = a.length-1;
        
        while(low < high)
        {
            output = Math.max(output, Math.min(a[low], a[high])*(high-low));
            
            if(a[low] == a[high])
            {
                low++;
                high--;
            }
            else if(a[low] < a[high])
            {
                low++;
            }
            else
            {
                high--;
            }                
        }
        
        return output;
    }
}
