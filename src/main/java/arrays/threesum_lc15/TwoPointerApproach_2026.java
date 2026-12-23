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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class TwoPointerApproach_2026 {
    
    public static void main(String[] args) {
        int[] nums = {-4, -1, -1, 0, 1, 2};
        
        TwoPointerApproach_2026 obj = new TwoPointerApproach_2026();
        
        System.out.println(obj.threeSumThatSumsTo0(nums));
    }
    
    // -4 -1 -1 0 1 2 5 5
    public List<List<Integer>> threeSumThatSumsTo0(int[] nums) {
        // List<List<Integer>> output = new List<List<Integer>>();
        List<List<Integer>> output = new LinkedList<>();

        Arrays.sort(nums);

        for(int i=0;i<nums.length-2;i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            
            int left = i+1;
            int right = nums.length-1;

            while(left < right) {
                if((nums[i] + nums[left] + nums[right]) < 0 ){
                    left++;

                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                } else if((nums[i] + nums[left] + nums[right]) > 0 ){
                    right--;

                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else {
                    ArrayList<Integer> sol = new ArrayList<>();
                    
                    sol.add(nums[i]);sol.add(nums[left]);sol.add(nums[right]);
    
                    output.add(sol);

                    left++;
                    right--;

                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }
        
        return output;
    }
}
