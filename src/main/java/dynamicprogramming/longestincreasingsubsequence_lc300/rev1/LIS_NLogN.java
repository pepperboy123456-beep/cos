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
public class LIS_NLogN {
    public static void main(String[] args) {
//        int[] a = {1, 3, 4, -1, 5, 8, 2, 3, 12, 7, 9, 10};
        int[] a = {3, 4, -1, 0, 6, 2, 3};
        
        LIS_NLogN obj = new LIS_NLogN();
        
        obj.print(a);
        System.out.println(obj.lengthOfLIS(a));
        System.out.println(obj.lengthOfLISNoInitialization(a));
    }
    
    public int lengthOfLIS( int[] a)
    {
        if(a == null || a.length == 0)
            return 0;
        
        int max = 1;
        
        // this array stores the smallest value among all sequences that end at this index (have length index+1)  
        int[] temp = new int[a.length];
        Arrays.fill(temp, Integer.MAX_VALUE);
        
        for(int i = 0;i<a.length;i++)
        {
            int index = Arrays.binarySearch(temp, a[i]);
            if(index < 0)
            {
                index = -(index+1);
            }
            temp[index] = a[i];
            max = Math.max(max, index+1);
        }
        
        return max;
    }
    
    public int lengthOfLISNoInitialization(int[] a)
    {
        if(a == null || a.length == 0)
            return 0;
        
        int[] temp = new int[a.length];
        int len = 0;
        
        for(int i = 0;i<a.length;i++)
        {
            int index = Arrays.binarySearch(temp, 0, len, a[i]);
            if(index < 0)
                index = -(index + 1);
            
            if(index == len)
                len++;
            
            temp[index] = a[i];
        }
        
        return len;
    }
    
    public void print(int[] a){
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
