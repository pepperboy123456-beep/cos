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
public class QuickSortMiddleElementPivot_AftabMethod {
    public static void main(String[] args) {
        QuickSortMiddleElementPivot_AftabMethod obj = new QuickSortMiddleElementPivot_AftabMethod();
        
        int[] a = new int[100];
        for(int i = 0;i<100;i++)
            a[i] = (int)(Math.random()*100);
        
        obj.quickSort(a);
        obj.print(a);
    }
    
    public void quickSort(int[] a)
    {
        quickSort(a, 0, a.length-1);
    }
    
    public void quickSort(int[] a, int low, int high)
    {
        if(low >= high)
            return;
        
        int pivotIndex = partition(a, low, high);
        quickSort(a, low, pivotIndex-1);
        quickSort(a, pivotIndex+1, high);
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
