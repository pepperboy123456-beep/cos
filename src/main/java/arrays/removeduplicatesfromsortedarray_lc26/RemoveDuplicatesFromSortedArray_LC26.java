/*
 * RemoveDuplicatesFromSortedArray_LC26.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.removeduplicatesfromsortedarray_lc26;

/**
 * @author aftabhassan
 *
 */
public class RemoveDuplicatesFromSortedArray_LC26 {
    public static void main(String[] args) {
        
    }
    
 // [1 1 2 2 3 4 4 5 6 7 7 8 ]
    public int removeDuplicates(int[] a) {
        
        if( a == null || a.length == 0)
            return 0;
            
        int start = 0;
        for(int i = 0;i<a.length;i++)
        {
            if( (i == 0) || (a[i] != a[i-1]) )
            {
                a[start++] = a[i];
            }
        }
        
        return start;
    }

    // [1 1 2 2 3 4 4 5 6 7 7 8 ]
    public int removeDuplicatesUsingPrevVariable(int[] a) {
        
        if( a == null || a.length == 0)
            return 0;
        
        int start = 0;
        int prev = a[0];
        for(int i = 0;i<a.length;i++)
        {
            if( (i == 0) || (a[i] != prev) )
            {
                a[start++] = a[i];
                prev = a[i];
            }
        }
        
        return start;
    }
}
