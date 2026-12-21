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
package sorting.relativeranks_lc506.rev1;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        int[] nums = {10,3,8,9,4};
        
        obj.print(obj.findRelativeRanks(nums));
    }
    
    /*
     * Aftab : https://stackoverflow.com/questions/4859261/get-the-indices-of-an-array-after-sorting
     */
    public String[] findRelativeRanks(int[] nums) {
        String[] output = new String[nums.length];
        
        Integer[] rank = new Integer[nums.length];
        
        for(int i = 0;i<rank.length;i++)
            rank[i] = i;
            
        Arrays.sort(rank, new Comparator<Integer>(){
           
           @Override
           public int compare(Integer o1, Integer o2)
           {
               if(nums[o1] < nums[o2])
                return 1;
               else if(nums[o1] > nums[o2])
                return -1;
               else
               return 0;
           }
        });
        
        for(int i = 0;i<rank.length;i++)
        {
            if(i == 0)
                output[rank[i]] = "Gold Medal";
            else if(i == 1)
                output[rank[i]] = "Silver Medal";
            else if(i == 2)
                output[rank[i]] = "Bronze Medal";
            else
                output[rank[i]] = String.valueOf(i+1);
        }
        
        return output;
    }
    
    public void print(String[] sArr)
    {
        for(int i = 0;i<sArr.length;i++)
            System.out.print(sArr[i] + ", ");
        System.out.println("");
    }
}
