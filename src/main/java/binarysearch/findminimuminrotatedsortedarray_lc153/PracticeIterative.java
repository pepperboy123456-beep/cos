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
public class PracticeIterative {
    public static void main(String[] args) {
        PracticeIterative obj = new PracticeIterative();
        
        int[] a = {4, 5, 6, 7, 1, 2, 3};
        
        System.out.println(obj.findMin(a));
    }
    
    public int findMin(int[] a) {
        int low = 0, high = a.length-1;
        
        while(low <= high)
        {
            if(a[low] < a[high])
                return a[low];
                        
            int mid = low + (high-low)/2;            
            if(a[mid] >= a[low])
                low = mid+1;            
            else
                high = mid;
        }
        
        return a[low];
    }
}
