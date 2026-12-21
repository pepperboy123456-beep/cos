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
public class OptimizedLinear {
    public static void main( String[] args ) {
        OptimizedLinear obj = new OptimizedLinear();
//        int[] a = {1,2,3,4,5,6};
        int[] a = {4, 3, 1, 5};
        System.out.println( obj.findPeakElement( a ) );
    }
  
    /* This works because the element at index -1 is given to be Integer.MIN_VALUE */
    public int findPeakElement(int[] a) {
        for(int i = 0;i<a.length-1;i++)
        {
            if(a[i] > a[i+1])
                return i;
        }
        return a.length-1;//because the element at index a.length is given to be Integer.MIN_VALUE
    }
}
