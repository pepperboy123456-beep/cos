/*
 * MergeSort.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.kthlargestelementinanarray_lc215.rev1;

/**
 * @author aftabhassan
 *
 */
public class QuickSelectMiddleElementPivot_AftabMethod {
    public static void main(String[] args) {
        QuickSelectMiddleElementPivot_AftabMethod obj = new QuickSelectMiddleElementPivot_AftabMethod();
        
        int[] a = {1, 4, 2, 3, 5, 6};
        for(int i = 0;i<=a.length+10;i++)
            System.out.println(i + "th smallest : " + obj.findKthLargest(a, i));        
    }
   
    public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length-1, nums.length-k);
    }

    /*
     * AFTAB : In quick sort, the partition and onwards is same,
     * only the quickSort method is replaced by the quickSelect method, with one extra parameter
     */
    public int quickSelect(int[] a, int low, int high, int k)
    {
        if(low > high)
            return -1;
        
        int partitionIndex = partition(a, low, high);
        
        if(partitionIndex == k)
            return a[partitionIndex];
        else if(k < partitionIndex)
            return quickSelect(a, low, partitionIndex-1, k);
        else
            return quickSelect(a, partitionIndex+1, high, k);
    }
    
    public int partition(int[] a, int low, int high)
    {
        int pivotIndex = (low+(high-low)/2);
        while(low<high)
        {
            while(a[low] <= a[pivotIndex] && low!=pivotIndex)
                low++;
            
            while(a[high] >= a[pivotIndex] && high!=pivotIndex)
                high--;
            
            if(low!=high)
            {
                swap(a, low, high);
                if(pivotIndex == low)
                    pivotIndex = high;
                else if(high == pivotIndex)
                    pivotIndex = low;
            }
        }
        
        return low;
    }
    
    public void swap(int[] a, int i1, int i2)
    {
        int t = a[i1];
        a[i1] = a[i2];
        a[i2] = t;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " ");
        System.out.println("");
    }
}
