/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.wigglesort_lc280.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
//        int[] a = {3, 5, 2, 1, 6, 4};
//        int[] a = {3, 5, 2, 1, 6, 4, 7};
//        int[] a = {3, 5, 2, 1, 6, 4};
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        
        Practice obj = new Practice();
        
        obj.wiggleSort(a);
        
        obj.print(a);
    }
    
    public void wiggleSort(int[] a) {
        for(int i = 0;i<a.length-1;i++)
        {
            if( (i%2)==0 && a[i]>a[i+1] )
                swap(a, i, i+1);
            else if( (i%2)==1 && a[i]<a[i+1] )
                swap(a, i, i+1);                
        }
    }
    
    public void swap(int[] a, int i, int j)
    {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
    
    public void print(int[] a)
    {
        for(int i  = 0;i < a.length;i++)
            System.out.print(a[i] + " ");
    }
}
