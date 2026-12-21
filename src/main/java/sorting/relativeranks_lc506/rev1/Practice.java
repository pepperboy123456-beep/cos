/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.relativeranks_lc506.rev1;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 * http://stackoverflow.com/questions/42971566/getting-rank-of-element-upon-sorting-the-array
 */
public class Practice {
    public static void main(String[] args) {
//        int[] nums = {10, 5, 4,9, 8,3,2,1,6,7};
//        int[] nums = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
//        int[] nums = {5, 4, 3, 2, 1};
        int[] nums = {10, 3, 8, 9, 4};
        
        Practice obj = new Practice();
        
        String[] output = obj.findRelativeRanks(nums);
        for(int i = 0;i<output.length;i++)
            System.out.print(output[i] + " ");
    }
    
    public String[] findRelativeRanks(int[] a) {
        String[] output = new String[a.length];
        
        if(a == null || a.length == 0)
            return output;
        
        // a    : 10 3 8 9 4
        //ranks :  0 1 2 3 4 
        Integer[] ranks = new Integer[a.length];
        for(int i = 0;i<a.length;i++)
            ranks[i] = i;
        
        // at the end of this
        // ranks : 0 3 2 4 1
        // sorted in descending order, but instead of saving values, we save index positions 
        Arrays.sort(ranks, new Comparator<Integer>(){
            @Override
            public int compare(Integer i, Integer j)
            {
                // want to sort in descending order
                if(a[i] > a[j])
                    return -1;
                else
                    return 1;
            }
        });
        
        if(ranks.length >= 1)
            output[ranks[0]] = "Gold Medal";
        
        if(ranks.length >= 2)
            output[ranks[1]] = "Silver Medal";
        
        if(ranks.length >= 3)
            output[ranks[2]] = "Bronze Medal";
        
        for(int i = 3;i<ranks.length;i++)
        {
            output[ranks[i]] = String.valueOf(i+1);
        }
        
        return output;
    }
}
