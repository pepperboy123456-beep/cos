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
public class MergeSort {
    public static void main(String[] args) {
//        int[] a = {1, 4, 2, 3};
        int[] a = {1, 4, 7, 9, 8, 2, 5, 6, 3};
        
        MergeSort obj = new MergeSort();
        
        obj.print(a);
        obj.mergeSort(a);
        obj.print(a);
    }
    
    public void mergeSort(int[] a)
    {
        
    }
       
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
