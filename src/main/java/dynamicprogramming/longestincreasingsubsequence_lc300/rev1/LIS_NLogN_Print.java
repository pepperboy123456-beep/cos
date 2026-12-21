/*
 * LIS_NLogN.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.longestincreasingsubsequence_lc300.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class LIS_NLogN_Print {
    public static void main(String[] args) {
        int[] a = {3, 4, -1, 5, 8, 2, 3, 12, 7, 9, 10};
        
        LIS_NLogN_Print obj = new LIS_NLogN_Print();
        
        obj.print(a);
        obj.print(obj.LIS_Nlogn_print(a));
    }
    
    public int[] LIS_Nlogn_print( int[] a)
    {
        if(a.length == 1)
            return a;
        
        int[] source = new int[a.length];
        Arrays.fill(source, -1);
        int[] temp = new int[a.length];
        int len = 0;
        
        for(int i = 0;i<a.length;i++)
        {
            int index = binarySearch(temp, a, 0, len-1, a[i], Integer.MAX_VALUE);
            if(index == len)
                len++;
            
            temp[index] = i;
            if(index > 0)
            {
                source[i] = temp[index-1];
            }
        }
        
        int[] output = new int[len];
        int val = temp[len-1];
        output[--len] = a[val];
        while( source[val] >= 0 )
        {
            output[--len] = a[source[val]];
            val = source[val];
        }
        
        return output;
    }
    
    public int binarySearch(int[] temp, int[] a, int low, int high, int key, int prev)
    {
        //Linear
//        for(int i = low;i<=high;i++)
//        {
//            if(a[temp[i]] >= key)
//                return i;
//        }
//        return high+1;
        
        //Binary
        if(low>high)
            return (prev==Integer.MAX_VALUE)?high+1:prev;
        
        int mid = (low+(high-low)/2);
        if(a[temp[mid]] == key)
            return mid;
        
        if(a[temp[mid]] > key)
            return binarySearch(temp, a, low, mid-1, key, mid);
            
        return binarySearch(temp, a, mid+1, high, key, prev);
    }
    
    public void print(int[] a){
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
