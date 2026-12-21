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
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    // http://www.geeksforgeeks.org/find-a-triplet-that-sum-to-a-given-value/
    // https://leetcode.com/problems/3sum/#/solutions
    public static void main(String[] args) {
        int[] nums = {-4, -1, -1, 0, 1, 2};
        
        Solution obj = new Solution();
        
        System.out.println(obj.threeSum(nums));
    }
    
    // -4 -1 -1 0 1 2 5 5
    public List<List<Integer>> threeSum(int[] a) {
        List<List<Integer>> output = new LinkedList<>();
        
        Arrays.sort(a);
        
        for(int i = 0;i<a.length;i++)//could do a.length-2 here 
        {
            if(i>0 && a[i]==a[i-1])//skip
                continue;
            
            int low = i+1;
            int high = a.length-1;
            
//            while(low < high && low<a.length && high>=0) //not needed since low will never be a.length, since bounded by high
            while(low < high )
            {
                int sum = a[i] + a[low] + a[high];
                
                if(sum == 0)
                {
                    output.add(Arrays.asList(a[i], a[low], a[high]));
                    low++;
                    high--;
                    while(low<high && a[low]==a[low-1])//skip
                        low++;
                    while(high>low && a[high]==a[high+1])//skip
                        high--;
                }            
                else if(sum < 0)
                    low++;
                else
                    high--;
            }
        }
        
        return output;
    }
}
