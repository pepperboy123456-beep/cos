/*
 * FindFirstOccurrence.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.countoccurrenceinsortedarray.rev2;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        
        int[] a = {1, 2, 2, 2, 2, 2, 2, 3, 3, 4};
        
        Practice2 obj = new Practice2();
        
        System.out.println(obj.getCount(a, 4));
    }
    
    public int getCount(int[] a, int key)
    {
        int firstIndex = getFirstIndex(a, 0, a.length-1, key);
        if(firstIndex == Integer.MAX_VALUE)
            return 0;
                
        int lastIndex = getLastIndex(a, 0, a.length-1, key);
        
        return lastIndex-firstIndex+1;
    }
    
    public int getFirstIndex(int[] a, int low, int high, int key)
    {
        if(low > high)
            return Integer.MAX_VALUE;
        
        int mid = low + (high-low)/2;
        
        if(a[mid] > key)
            return getFirstIndex(a, low, mid-1, key);
        
        else if(a[mid] < key)
            return getFirstIndex(a, mid+1, high, key);
        
        else
            return Math.min(mid, getFirstIndex(a, low, mid-1, key));
    }
    
    public int getLastIndex(int[] a, int low, int high, int key)
    {
        if(low > high)
            return Integer.MIN_VALUE;
        
        int mid = low + (high-low)/2;
        
        if(a[mid] > key)
            return getLastIndex(a, low, mid-1, key);
        
        else if(a[mid] < key)
            return getLastIndex(a, mid+1, high, key);
        
        else
            return Math.max(mid, getLastIndex(a, mid+1, high, key));
    }
}
