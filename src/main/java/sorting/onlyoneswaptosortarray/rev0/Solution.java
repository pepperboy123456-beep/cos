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
package sorting.onlyoneswaptosortarray.rev0;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
//        int[] a = {10, 20, 60, 40, 50, 30};
//        int[] a = {10, 20, 40, 30, 50, 60};
        int[] a = {1, 5, 3};
        obj.print(a);
        obj.sortArray(a);
        obj.print(a);
    }
    
    public void sortArray(int[] a)
    {
        for(int i = a.length-1;i>0;i--)
        {
            if(a[i] < a[i-1])
            {
                int first = i;
                int second = i-1;
                while(a[second] >= a[first])
                    second--;
                second = second+1;
                swap(a, first, second);
                break;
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
