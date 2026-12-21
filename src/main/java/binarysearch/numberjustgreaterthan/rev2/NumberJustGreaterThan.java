/*
 * NumberJustLessThan.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.numberjustgreaterthan.rev2;

/**
 * @author aftabhassan
 *
 */
public class NumberJustGreaterThan {
    public static void main( String[] args ) {
        int[] a = {10, 30, 50, 70, 90, 100};
        
        NumberJustGreaterThan obj = new NumberJustGreaterThan();
        for(int i = 0;i<110;i++)
        {
            System.out.println( "i == " + i );
            System.out.println( obj.search( a, i, 0, a.length-1 ) );
            System.out.println( obj.search( a, i, Integer.MAX_VALUE, 0, a.length-1 ) );
            System.out.println( obj.searchNoMin( a, i, 0, a.length-1 ) );
            System.out.println( "" );
        }
                    
//        System.out.println( obj.search( a, 101, 0, a.length-1 ) );
//        System.out.println( obj.search( a, 31, Integer.MAX_VALUE, 0, a.length-1 ) );
//        System.out.println( obj.searchNoMin( a, 30, 0, a.length-1 ) );
    }
     
    /* This question is actually, element at index just to the right of key 
     *         0 1 2 3  4  5  6  7  8
     * Example 1 5 7 10 12 15 18 30 35
     *         _ _      __
     * Say key == 3
     * 12/5/Integer.MAX_VALUE
     * */
    public int search(int[] a, int key, int low, int high)
    {
        if(low > high)
            return Integer.MAX_VALUE; 
        
        int mid = (low+high)/2;
        
        
        if(a[mid] > key)
            return Math.min( a[mid], search( a, key, low, mid-1 ) );
        /*
         * The purpose of this Math.min is only to handle Integer.MAX_VALUE
         * Otherwise, it is obvious that all numbers to the left of mid, ie, a[low, mid-1] will be less than a[mid] 
         */
        else //<= remember equal to also, since we want an element strictly greater than the key
            return search( a, key, mid+1, high );
    }
    
    /*
     * In this method, at every point, you are basically saving the best answer at that point/from the main upto that that point
     * if(a[mid] > key) you're sure that this is better than the value until then, whereas, in closest question, you still
     * have to compare the magnitude, and check with prev, because it's possible that there is a number in the other direction
     * which is smaller diff in terms of magnitude  
     */
    public int search(int[] a, int key, int prev, int low, int high)
    {
        if(low > high)
            return prev;
        
        int mid = (low + high)/2;
        
        if(a[mid] > key)
            return search( a, key, a[mid], low, mid-1 );
        
        else
            return search( a, key, prev, mid+1, high );
     }
    
    public int searchNoMin(int[] a, int key, int low, int high)
    {
        if(low > high)
            return Integer.MAX_VALUE;
        
        int mid = (low + high)/2;
        
        if(a[mid] > key )
        {
            int left = searchNoMin( a, key, low, mid-1 );
            if(left == Integer.MAX_VALUE)
                return a[mid];
            else
                return left;
        }
        
        else
        {
            return searchNoMin( a, key, mid+1, high );
        }
    }
}
