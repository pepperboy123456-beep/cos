/*
 * ArraySortDesendingOrder.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class ArraySortDesendingOrder {
    public static void main(String[] args) {
//        int[] a = {1,2,3,4,5,6};
        int[] a = {1,2,3,4,5};
        
        ArraySortDesendingOrder obj = new ArraySortDesendingOrder();
        
        obj.print(a);
        obj.sortInDescnedingOrder(a);
        obj.print(a);
    }
    
    public void sortInDescnedingOrder( int[] a)
    {
        Arrays.sort(a);
        
        for(int i = 0;i<a.length/2;i++)
        {
            swap(a, i, a.length-1-i);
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
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
