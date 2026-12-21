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
package sorting.onlyoneswaptosortarray.hitachi.rev2;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        int[] a = {1, 3, 2, 4, 0, 5};
        
        Solution obj = new Solution();
        
        obj.print(a);
        obj.sort(a);
        obj.print(a);
    }
    
    public void sort(int[] a)
    {
        if(a == null || a.length == 0)
            return;
        
        for(int i = 0;i<a.length;i++)
        {
            while(a[i] != i)
            {
                swap(a, i, a[i]);
            }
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
