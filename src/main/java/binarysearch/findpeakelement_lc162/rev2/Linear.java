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
public class Linear {
    public static void main( String[] args ) {
        Linear obj = new Linear();
//        int[] a = {1,2,3,4,5,6};
        int[] a = {5, 5, 4};
        System.out.println( obj.findPeakElement( a ) );
    }
    
    public int findPeakElement(int[] a) {
        for(int i = 0;i<a.length;i++)
        {
            int prev = (i==0)?Integer.MIN_VALUE:a[i-1];
            int next = (i==a.length-1)?Integer.MIN_VALUE:a[i+1];
            if(a[i] > prev && a[i] > next)
                return i;
        }
        return a.length-1;
    }
}
