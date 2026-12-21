/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.shortestunsortedcontinuoussubarray_lc581;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class SortingMethod {
    
    
    public static void main(String[] args) {
//        int[] a = {1, 2, 4, 7, 10, 11, 7, 12, 6, 7, 16, 18, 19};
//        int[] a = {1, 2, 3, 6, 5, 7, 4, 8, 9, 10};
        int[] a = {2, 6, 4, 8, 10, 9, 15};
//        int[] a = {Integer.MAX_VALUE, 1, 2, 3, 4, 5, 6, 7, 8, Integer.MIN_VALUE};
        
        SortingMethod obj = new SortingMethod();
        System.out.println(obj.findUnsortedSubarray(a));
    }
    
    public int findUnsortedSubarray(int[] a)
    {
        int[] sorted = a.clone();
        Arrays.sort(sorted);
        int low = a.length, high=0;
        
        for(int i = 0;i<a.length;i++)
        {
            if(a[i] != sorted[i])
                low = Math.min(low, i);
            
            if(a[a.length-1-i] != sorted[a.length-1-i])
                high = Math.max(high, a.length-1-i);
        }
        
        return (high - low >= 0 ? high - low + 1 : 0);
    }
    
    // Works, but not so elegant
//    public int findUnsortedSubarray(int[] a)
//    {
//        int[] sorted = new int[a.length];
//        for(int i = 0;i<a.length;i++)
//            sorted[i] = a[i];
//        Arrays.sort(sorted);
//        
//        int low = -1, high = -2;
//        for(int i = 0;i<a.length;i++)
//        {
//            if( (low == -1)  && (a[i] != sorted[i]) )
//                low = i;
//            
//            if( (high == -2 ) && (a[a.length-1-i] != sorted[a.length-1-i]) )
//                high = a.length-1-i;
//        }
//        
//        return high-low+1;
//    }
    
}
