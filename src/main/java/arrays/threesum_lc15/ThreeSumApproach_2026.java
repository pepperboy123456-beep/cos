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
import java.util.Collections;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class ThreeSumApproach_2026 {
    
    public static void main(String[] args) {
        int[] nums = {-4, -1, -1, 0, 1, 2};
        
        ThreeSumApproach_2026 obj = new ThreeSumApproach_2026();
        
        System.out.println(obj.threeSumThatSumsTo0(nums));
    }
    
    // -4 -1 -1 0 1 2 5 5
    public List<List<Integer>> threeSumThatSumsTo0(int[] nums) {
        // List<List<Integer>> output = new List<List<Integer>>();
        List<List<Integer>> output = new LinkedList<>();
        HashSet<List<Integer>> uniqueTriplets = new HashSet<>();
        Hashtable<Integer, Integer> map = new Hashtable<Integer, Integer>();

        for(int i=0;i<nums.length;i++) {
            map.put(nums[i], i);
        }

        for(int i=0;i<nums.length-2;i++) {
            for(int j=i+1;j<nums.length;j++) {
                int remaining  = -(nums[i] + nums[j]);

                Integer lastIndex = map.get(remaining);

                if (lastIndex != null && lastIndex > j) {
                    // Found three distinct indices!
                    // nums[i], nums[j], nums[lastIndex]
                    ArrayList<Integer> sol = new ArrayList<>();
                    
                    sol.add(nums[i]);sol.add(nums[j]);sol.add(remaining);
    
                    Collections.sort(sol);

                    if (!uniqueTriplets.contains(sol)) {
                        uniqueTriplets.add(sol);
                        output.add(sol);
                    }
                }
            }
        }
        
        return output;
    }
}
