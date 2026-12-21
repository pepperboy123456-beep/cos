/*
 * Practice.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.searchinsertposition_lc35.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        int[] a = {10, 30, 50, 70, 90, 100};
        
        Practice2 obj = new Practice2();
        
        System.out.println(obj.searchInsert(a, 101));
    }
    
    public int searchInsert(int[] a, int target) {        
        int position = searchInsert(a, target, 0, a.length-1);
               
        return (position != -1)?position:a.length;
    }
    
    public int searchInsert(int[] a, int target, int low, int high) {
        
        if(low > high)
            return -1;
        
        int mid = low + (high-low)/2;
        
        if(a[mid] >= target)
        {
            int left = searchInsert(a, target, low, mid-1);
            if(left == -1)
                return mid;
            return left;
        }
        
        else
        {
            return searchInsert(a, target, mid+1, high);
        }
    }
    
    // Think in terms of finding a value, (value just greater than key), as opposed to finding an index
    // This code is from : binarysearch.numberjustgreaterthan.rev2;
//    public int search(int[] a, int key, int low, int high)
//    {
//        if(low > high)
//            return Integer.MAX_VALUE; 
//        
//        int mid = (low+high)/2;
//        
//        
//        if(a[mid] > key)
//            return Math.min( a[mid], search( a, key, low, mid-1 ) );
//        /*
//         * The purpose of this Math.min is only to handle Integer.MAX_VALUE
//         * Otherwise, it is obvious that all numbers to the left of mid, ie, a[low, mid-1] will be less than a[mid] 
//         */
//        else //<= remember equal to also, since we want an element strictly greater than the key
//            return search( a, key, mid+1, high );
//    }    
}
