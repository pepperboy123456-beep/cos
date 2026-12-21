/*
 * QuickSort.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.quicksort;

/**
 * @author aftabhassan
 *
 */
public class QuickSort {
    public static void main(String[] args) {
//        int[] a = {1, 4, 2, 3};
        int[] a = {1, 4, 7, 9, 8, 2, 5, 6, 3};
        
        QuickSort obj = new QuickSort();
        
        obj.print(a);
        obj.quickSort(a);
        obj.print(a);
    }
    
    public void quickSort(int[] a)
    {
        quickSort(a, 0, a.length-1);
    }
    
    public void quickSort(int[] a, int low, int high)
    {
        if(low > high)
            return;
        
        int pivotIndex = quickSortHelper(a, low, high);
        quickSort(a, low, pivotIndex-1);
        quickSort(a, pivotIndex+1, high);
    }
    
    public int quickSortHelper(int[] a, int low, int high)
    {
        int pivotIndex = low+(high-low)/2;
        
        while(low < high)
        {            
            while(low<pivotIndex && a[low]<=a[pivotIndex])
                low++;
            while(high>pivotIndex && a[high]>=a[pivotIndex])
                high--;
            
            if(low != high)
            {
                swap(a, low, high);
                if(pivotIndex == low)
                    pivotIndex = high;
                else if(pivotIndex == high)
                    pivotIndex = low;
                
//                low++;
//                high--;
            }
        }
        System.out.println("Pivot on index : " + low);
        print(a);
        System.out.println("");
        return low;
    }
    
    public void swap(int[] a, int i, int j)
    {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;        
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
