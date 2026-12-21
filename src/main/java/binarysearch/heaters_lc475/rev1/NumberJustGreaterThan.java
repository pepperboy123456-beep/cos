/*
 * NumberJustGreaterThan.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.heaters_lc475.rev1;

/**
 * @author aftabhassan
 *
 */
public class NumberJustGreaterThan {
    public static void main(String[] args) {
        int[] a = {15, 25, 30, 50, 60, 75, 80, 100, 120, 125, 140, 150, 160, 175, 180};
        
        NumberJustGreaterThan obj = new NumberJustGreaterThan();
        
        for(int i = 0;i<200;i++)
        {
            System.out.println(obj.fun(a, i));
            System.out.println(obj.fun(a, 0, a.length-1, i));
            System.out.println("");
        }
    }
    
    public int fun(int[] a, int key)
    {
        return fun(a, 0, a.length-1, key, Integer.MAX_VALUE);
    }
    
    public int fun(int[] a, int low, int high, int key, int prev)
    {
        if(low > high)
            return prev;
        
        int mid = (low + (high-low)/2);
        
        if(a[mid] > key)
            return fun(a, low, mid-1, key, a[mid]);
        
        else
            return fun(a, mid+1, high, key, prev);
    }
    
    public int fun(int[] a, int low, int high, int key)
    {
        if(low > high)
            return Integer.MAX_VALUE;
        
        int mid = (low + (high-low)/2);
        
        if(a[mid] > key)
        {
            int left = fun(a, low, mid-1, key);
            return Math.min(left, a[mid]);
        }
        else
        {
            return fun(a, mid+1, high, key);
        }
    }
}
