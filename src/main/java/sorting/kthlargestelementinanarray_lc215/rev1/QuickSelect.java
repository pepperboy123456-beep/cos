/*
 * QuickSelect.java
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
public class QuickSelect {
    public static void main(String[] args) {
        QuickSelect obj = new QuickSelect();
        
        int[] a = {1, 4, 2, 3, 5, 6};
        for(int i = 0;i<=a.length+10;i++)
            System.out.println(i + "th largest : " + obj.findKthLargest(a, i));
        
        System.out.println("");
        
        for(int i = 0;i<=a.length+10;i++)
            System.out.println(i + "th smallest : " + obj.quickSelect(a, i));
    }
    
    public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, nums.length-k);
    }
    
    public int quickSelect(int[] a, int k)
    {
        return quickSelect(a, 0, a.length-1, k);
    }
    
    public int quickSelect(int[] a, int low, int high, int k)
    {
        if(low > high)
            return -1;
        
        int pivotIndex = partition(a, low, high);
        if(pivotIndex == k)
            return a[pivotIndex];
        else if(pivotIndex > k)
            return quickSelect(a, low, pivotIndex-1, k);
        else
            return quickSelect(a, pivotIndex+1, high, k);
    }
    
    public int partition(int[] a, int low, int high)
    {
        int pivotIndex = low;
        
        while(low <= high)
        {
            while(low<=high && a[low] <= a[pivotIndex])
                low++;
            
            while(high>=low && a[high] > a[pivotIndex])
                high--;
            
            if(low <= high)
            {
                swap(a, low, high);
            }    
        }
        swap(a, pivotIndex, high);
        
        return high;
    }
    
    public void swap(int[] a, int low, int high)
    {
        int t = a[low];
        a[low] = a[high];
        a[high] = t;
    }
}
