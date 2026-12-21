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
package sorting.wigglesortii_lc324;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main(String[] args) {
        int[] a = {2, 7, 5, 3, 6, 1, 4};
        
        Copied obj = new Copied();
        
        obj.wiggleSort(a);
        obj.print(a);
    }
    
    public void wiggleSort(int[] nums) {
        int median = findKthLargest(nums, (nums.length + 1) / 2);
        int n = nums.length;

        int left = 0, i = 0, right = n - 1;

        while (i <= right)
        {
            int newIndexI = newIndex(i,n);
            
            if (nums[newIndexI] > median)
            {
                int newIndexLeft = newIndex(left,n);
//                swap(nums, newIndexLeft, newIndexI );
                swap(nums, i, left );
                left++;
                i++;
            }
            else if (nums[newIndexI] < median)
            {
                int newIndexRight = newIndex(right,n);
//                swap(nums, newIndexRight, newIndexI);
                swap(nums, i, right);
                right--;
            }
            else
            {
                i++;
            }
        }
    }

    private int newIndex(int index, int n) {
        return (1 + 2*index) % (n | 1);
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
    
    public void print(int[] a)
    {
        for(int i  = 0;i < a.length;i++)
            System.out.print(a[i] + " ");
    }
}
