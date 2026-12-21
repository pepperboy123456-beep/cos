/*
 * LISN2.java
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
public class Practice_NLogN {
    public static void main(String[] args) {
        int[] a = {10,9,2,5,3,7,101,18};
        
        Practice_NLogN obj = new Practice_NLogN();
        
        System.out.println(obj.lengthOfLIS(a));
    }
    
    public int lengthOfLIS( int[] a)
    {
        if(a == null || a.length == 0)
            return 0;
        
        int count = 0;
        int[] temp = new int[a.length];
        Arrays.fill(temp, Integer.MAX_VALUE);
        
        for(int i = 0;i<a.length;i++)
        {
            int index = Arrays.binarySearch(temp, a[i]);
            if(index < 0)
                index = -(index+1);
            
            temp[index] = a[i];
            count = Math.max(count, index+1);//because when you insert at index 0, it's actually count 1
        }
        
        return count;
    }
    
    public void print(int[] a){
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
