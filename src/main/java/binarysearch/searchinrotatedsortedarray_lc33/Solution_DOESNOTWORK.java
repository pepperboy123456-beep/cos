/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.searchinrotatedsortedarray_lc33;

/**
 * @author aftabhassan
 *
 */
public class Solution_DOESNOTWORK {
    public static void main(String[] args) {
//        int[] a = {4, 5, 6, 7, 0, 1, 2};
//        int target = 4;
        
        int[] a = {1};
        int target = 0;
        
        Solution_DOESNOTWORK obj = new Solution_DOESNOTWORK();
        
        System.out.println(obj.search(a, target));
    }
    
    public int search(int[] nums, int target) {
        
        if(nums ==null || nums.length == 0)
            return -1;
        
        int partitionIndex = findPartitionIndex(nums, 0, nums.length-1);
        
//        int searchLeft = Arrays.binarySearch(Arrays.copyOfRange(nums, 0, partitionIndex),  target);
//        if(searchLeft >= 0)
//            return searchLeft;
//        int searchRight = Arrays.binarySearch(Arrays.copyOfRange(nums, partitionIndex, nums.length),  target);
//        return searchRight>=0?searchRight+partitionIndex:-1;
        
        int searchLeft = binarySearch(nums, 0, partitionIndex,  target);
        if(searchLeft >= 0)
            return searchLeft;
        int searchRight = binarySearch(nums, partitionIndex, nums.length,  target);
        return searchRight;
    }
    
    public int binarySearch(int[] a, int low, int high, int key)
    {
        if(low > high)
            return -1;
        
        int mid = low + (high-low)/2;
        
        if(a[mid] == key)
            return mid;
        else if(a[mid] > key)
            return binarySearch(a, low, mid-1, key);
        return binarySearch(a, mid+1, high, key);
    }
    
    public int findPartitionIndex(int[] a, int low, int high) {
        
        while(low <= high)
        {
            if(a[low] < a[high])
                return low;
                        
            int mid = low + (high-low)/2;            
            if(a[mid] >= a[low])
                low = mid+1;            
            else
                high = mid;
        }
        
        return low;
    }
    
//    public int findPartitionIndex(int[] a, int low, int high)
//    {
//        if(low > high)
//            return high;
//
//        if(a[low] < a[high])
//            return low;
//        
//        int mid = low + (high-low)/2;
//        
//        if(a[low] < a[mid])
//            return findPartitionIndex(a, mid+1, high);
//        else
//            return findPartitionIndex(a, low, mid-1);
//    }
}
