/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. all rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.firstmissingpositive_lc41.rev0_hitachifollowup;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
//        int[] a = {3,400,2,1};
        int[] a = {1, 2, 4, 2};
        System.out.println(obj.firstMissingPositive(a));
    }
    
    public int firstMissingPositive(int a[])
    {
        for(int i = 0;i<a.length;i++)
        {
            while(a[i]>0 && a[i]<=a.length && a[a[i]-1]!=a[i])
                swap(a, i, a[i]-1);
        }
        for(int i = 0;i<a.length;i++)
        {
            if(i+1 != a[i])
                return i+1;
        }
        return a.length+1;
    }
    
    public void swap(int[] a, int i, int j)
    {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
