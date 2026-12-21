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
public class Practice3 {
    public static void main(String[] args) {
//        int[] a = {10, 30, 50, 70, 90, 100};
        int[] a = {1, 3};
        
        Practice3 obj = new Practice3();
        
        System.out.println(obj.searchInsert(a, 2));
    }
    
    public int searchInsert(int[] a, int target) {        
        if(a==null)
            return -1;
        
        return searchInsert(a, target, 0, a.length-1);
    }
    
    public int searchInsert(int[] a, int target, int low, int high) {        
        if(low > high)
            return low;
        
        int mid = low + (high-low)/2;
        
        if(a[mid]==target)
            return mid;
        
        else if(a[mid] > target)
        {
            if(mid-1 >= 0 && a[mid-1] < target)
                return mid;
            return searchInsert(a, target, low, mid-1);
        }
        
        else
        {
            if(mid + 1 < a.length && a[mid+1] > target)
                return mid+1;
            return searchInsert(a, target, mid+1, high);
        }
    }
}
