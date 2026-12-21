/*
 * GFG.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.threesum_lc15;

import java.util.Arrays;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Aftab_PrintsDuplicatesAlsoSoDoesNotAnswerTheQuestion {
    
    // http://www.geeksforgeeks.org/find-a-triplet-that-sum-to-a-given-value/
    // https://leetcode.com/problems/3sum/#/solutions
    public static void main(String[] args) {
        int[] nums = {-4, -1, -1, 0, 1, 2};
        
        Aftab_PrintsDuplicatesAlsoSoDoesNotAnswerTheQuestion obj = new Aftab_PrintsDuplicatesAlsoSoDoesNotAnswerTheQuestion();
        
        System.out.println(obj.threeSum(nums));
    }
    
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> output = new LinkedList<>();
        Hashtable<Integer, Integer> myHashtable = new Hashtable<>();
        for(int i= 0;i<nums.length;i++)
            myHashtable.put(nums[i], i);
        
        for(int i = 0;i<nums.length;i++)
        {
            int sum = nums[i];
            
            for(int j = i+1;j<nums.length;j++)
            {
                sum = nums[i] + nums[j];
                if(myHashtable.containsKey(sum*-1))
                {
                    int remIndex = myHashtable.get(sum * -1);
                    if(remIndex > i && remIndex > j)
//                    if(remIndex != i && remIndex != j) // not good enough
                    {
                        System.out.println(nums[i]+ "," + nums[j] + "," + nums[remIndex]);
                        output.add(Arrays.asList(nums[i], nums[j], nums[remIndex]));
                    }                        
                }                    
            }
        }
        
        return output;
    }
}
