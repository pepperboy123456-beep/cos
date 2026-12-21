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
public class Solution {
    public static void main(String[] args) {
        
        int[] a = {1, 2, 2, 2, 2, 2, 3, 3, 4};
        
        Solution obj = new Solution();
        
        System.out.println(obj.getCount(a, 5));
    }
    
    public int getCount(int[] a, int key)
    {
        int firstIndex = firstIndex(a, key, 0, a.length-1);
        int lastIndex = lastIndex(a, key, 0, a.length-1);
        
        if(firstIndex == -1 || lastIndex == -1)
            return 0;
        
        return lastIndex-firstIndex+1;
    }
    
    public int firstIndex(int[] a, int key, int low, int high)
    {
        if(low > high)
            return -1;
        
        int mid = low + (high-low)/2;
        
        if(a[mid] == key && ((mid == 0) || a[mid-1] < key))
            return mid;
        
        else if(a[mid] >= key)
            return firstIndex(a, key, low, mid-1);
        
        else
            return firstIndex(a, key, mid+1, high);
    }
    
    public int lastIndex(int[] a, int key, int low, int high)
    {
        if(low > high)
            return -1;
        
        int mid = low + (high-low)/2;
        
        if(a[mid] == key && ((mid == a.length-1) || a[mid+1] > key))
            return mid;
        
        else if(a[mid] <= key)
            return lastIndex(a, key, mid+1, high);
        
        else
            return lastIndex(a, key, low, mid-1);
    }
}
