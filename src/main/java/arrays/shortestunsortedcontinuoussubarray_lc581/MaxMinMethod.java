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

/**
 * @author aftabhassan
 *
 */
public class MaxMinMethod {
    
    
    public static void main(String[] args) {
//        int[] a = {1, 2, 4, 7, 10, 11, 7, 12, 6, 7, 16, 18, 19};
//        int[] a = {1, 2, 3, 6, 5, 7, 4, 8, 9, 10};
        int[] a = {2, 6, 4, 8, 10, 9, 15};
//        int[] a = {Integer.MAX_VALUE, 1, 2, 3, 4, 5, 6, 7, 8, Integer.MIN_VALUE};
        
        MaxMinMethod obj = new MaxMinMethod();
        System.out.println(obj.findUnsortedSubarray(a));
    }
    
    // https://leetcode.com/articles/shortest-unsorted-continous-subarray/#approach-5-without-using-extra-space-accepted
    public int findUnsortedSubarray(int[] A)
    {
        int n = A.length, beg = -1, end = -2, min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        
        for (int i=0, j = n-1;i<n && j>=0;i++, j--)
        {
          max = Math.max(max, A[i]);
          min = Math.min(min, A[j]);
          
          if (A[i] < max)
              end = i;
          if (A[j] > min)
              beg = j;
        }
        
        System.out.println("beg=="+beg+",end=="+end);
        return end - beg + 1;
    }
    
    // Too complicated to understand
//    public int findUnsortedSubarray(int[] a)
//    {
//        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
//        int low = -1, high = -2;//remember : [low,high] is the start,end of the eventual sequence you want to sort
//
//        for(int i = 0;i<a.length;i++)
//        {
//            max = Math.max(max, a[i]);
//            if(a[i] < max)
//                high = i;
//            
//            min = Math.min(min, a[a.length-1-i]);
//            if(a[a.length-1-i] > min)
//                low = a.length-1-i;
//        }
//        
//        return high-low+1;
//    }
   
    // Too simple to understand, but 2*O(n)
//    public int findUnsortedSubarray(int[] a)
//    {
//        int toBeat = Integer.MIN_VALUE;
//        int low = -1, high = -2;//remember : [low,high] is the start,end of the eventual sequence you want to sort 
//        for(int i = 0;i<a.length;i++)
//        {
//            // in the forward direction, you want elements to be continuously increasing or equal
//            toBeat = Math.max(toBeat, a[i]);
//            if(a[i] < toBeat)
//                high = i;
//        }
//        
//        toBeat = Integer.MAX_VALUE;
//        for(int i = a.length-1;i>=0;i--)
//        {
//            // in the reverse direction, you want elements to be continuously decreasing or equal
//            toBeat = Math.min(toBeat, a[i]);
//            if(a[i] > toBeat)
//                low = i;
//        }
//        
//        return high-low+1;
//    }
    
}
