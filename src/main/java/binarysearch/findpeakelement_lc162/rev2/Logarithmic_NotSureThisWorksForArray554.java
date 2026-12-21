/*
 * Linear.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.findpeakelement_lc162.rev2;

/**
 * @author aftabhassan
 *
 */
public class Logarithmic_NotSureThisWorksForArray554 {
    public static void main( String[] args ) {
        Logarithmic_NotSureThisWorksForArray554 obj = new Logarithmic_NotSureThisWorksForArray554();
//        int[] a = {1,2,3,4,5,6};
//        int[] a = {1,2,3,1};
//        int[] a = {10,4,3,5,6,7};
//        int[] a = {1, 2, 3, 40, 5, 6, 7, 8, 9};
        int[] a = {5, 5, 4};
        System.out.println( obj.findPeakElement( a ) );
    }
  
    public int findPeakElement(int[] a) {
        
        return helper( a, 0, a.length-1 );
    }
    
    public int helper( int[] a, int low, int high )
    {
        if(low > high || low==a.length-1)
            return low;
        
        int mid = (low + high)/2;
        int midNext = mid+1;
        
        if(a[mid] > a[midNext])
            return helper( a, low, mid-1 );
        else
            return helper( a, mid+1, high );
    }
}
