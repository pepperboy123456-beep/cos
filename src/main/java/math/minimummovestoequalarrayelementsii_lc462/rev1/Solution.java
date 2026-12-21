/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package math.minimummovestoequalarrayelementsii_lc462.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        // 1 2 3 4 5 6
        // l l l h l h
        
        Solution obj = new Solution();
        
        System.out.println(obj.minMoves2(a));
    }
    
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int low = 0;
        int high = nums.length-1;
        int count = 0;
        
        while(low < high)
        {
            count += (nums[high]-nums[low]);
            low++;
            high--;
        }
        
        return count;
    }
}
