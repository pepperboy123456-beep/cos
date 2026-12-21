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
public class Iterative {
    public static void main(String[] args) {
        
        int[] a = {1, 2, 2, 2, 2, 2, 3, 3, 4};
        
        Iterative obj = new Iterative();
        
        System.out.println(obj.getCount(a, 2));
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
        while(low <= high)
        {
            int mid = low + (high-low)/2;
            
            if(a[mid] == key && ((mid == 0) || a[mid-1] < key))
                return mid;
            
            else if(a[mid] >= key)
            {
                high = mid-1;
            }                
            
            else
            {
                low = mid+1;
            }                
        }
        
        return -1;
    }
    
    public int lastIndex(int[] a, int key, int low, int high)
    {
        while(low <= high)
        {
            int mid = low + (high-low)/2;
            
            if(a[mid] == key && ((mid == a.length-1) || a[mid+1] > key))
                return mid;
            
            else if(a[mid] <= key)
            {
                low = mid+1;
            }
            
            else
            {
                high = mid-1;
            }
        }
       
        return -1;        
    }
}
