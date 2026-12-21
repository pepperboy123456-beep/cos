/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.findminimuminrotatedsortedarray_lc153;

/**
 * @author aftabhassan
 *
 */
public class PracticeRecursive {
    public static void main(String[] args) {
        PracticeRecursive obj = new PracticeRecursive();
        
        int[] a = {4, 5, 6, 7, 1, 2, 3};
        
        System.out.println(obj.findMin(a));
    }

    public int findMin(int[] a) {
        return findMin(a, 0, a.length-1);
    }
    
    public int findMin(int[] a, int low, int high) {
        if(low > high)
            return a[high];
        
        int mid = (low + (high-low)/2);
        
        if(a[low] < a[high])
            return a[low];
        
        else if(a[mid] >= a[low])
            return findMin(a, mid+1, high);
        
        else
            return findMin(a, low, mid);
    }
}
