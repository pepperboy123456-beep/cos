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
public class PracticeNumberClosestTo {
    public static void main( String[] args ) {
        int[] a = {10, 30, 51, 67, 90, 100};
        
        PracticeNumberClosestTo obj = new PracticeNumberClosestTo();
//        for(int i = -10;i<110;i++)
//        {
//            System.out.println( "i == " + i );
//            System.out.println( obj.search( a, i, 0, a.length-1 ) );
//            System.out.println( obj.search( a, Integer.MAX_VALUE, i,  0, a.length-1 ) );
//            System.out.println( obj.searchNoMin( a, i, 0, a.length-1 ) );
//            System.out.println( "" );
//        }
            
        System.out.println( obj.search( a, 60, 0, a.length-1 ) );
//        System.out.println( obj.search( a, Integer.MAX_VALUE, -1,  0, a.length-1 ) );
//        System.out.println( obj.searchNoMin( a, 60,  0, a.length-1 ) );
//        System.out.println( obj.searchMicrosoft( a, 60, 0, a.length-1 ) );
    }
    
    public int search(int[] a, int key, int low, int high)
    {
        if(low > high)
            return Integer.MAX_VALUE;
        
        int mid = (low + (high-low)/2);
        
        if(a[mid] == key)
            return a[mid];
        
        else if(a[mid] > key)
        {
            int left = search(a, key, low, mid-1);
            return Math.abs(left-key) < Math.abs(a[mid]-key)?left:a[mid];
        }
        
        else
        {
            int right = search(a, key, mid+1, high);
            return Math.abs(right-key) < Math.abs(a[mid]-key)?right:a[mid];
        }
    }
  
}
