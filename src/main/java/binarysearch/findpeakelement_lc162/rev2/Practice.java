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
public class Practice {
    public static void main( String[] args ) {
        Practice obj = new Practice();
//        int[] a = {1,2,3,4,5,6};
        int[] a = {4, 3, 1, 5};
        System.out.println( obj.findPeakElement( a ) );
    }
  
    public int findPeakElement(int[] a)
    {
        /*
         * If the second last element was greater than the last element, that would be the peak element
         * But, if the last element is greater than the second last, this would be the peak element, since it
         * is also greater than the (n+1)th element, which is anyways given to be -Inf         
         */
        for(int i = 0;i<a.length-1;i++)
        {
            if(a[i] > a[i+1])
                return i;
        }
        return a.length-1;
    }
}
