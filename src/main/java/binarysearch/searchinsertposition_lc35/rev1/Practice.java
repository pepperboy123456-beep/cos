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
public class Practice {
    public static void main(String[] args) {
        
    }
    
    public int searchInsert(int[] a, int target) {        
        return searchInsert(a, target, 0, a.length-1) + 1;
    }
    
    // Finding the first index less than target
    public int searchInsert(int[] a, int target, int low, int high) {
        
        if(low > high)
            return -1;
        
        int mid = low + (high-low)/2;
        if(a[mid] >= target)
            return searchInsert(a, target, low, mid-1);
        
        else
        {
            int index = searchInsert(a, target, mid+1, high);
            if(index == -1 || a[mid] > a[index])
                return mid;
            return index;
        }
    }
}
