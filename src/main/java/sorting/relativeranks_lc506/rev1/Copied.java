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

/**
 * @author aftabhassan
 * http://stackoverflow.com/questions/42971566/getting-rank-of-element-upon-sorting-the-array
 */
public class Copied {
    public static void main(String[] args) {
        int[] nums = {10, 5, 4,9, 8,3,2,1,6,7};
//        int[] nums = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        
        Copied obj = new Copied();
        
        String[] output = obj.findRelativeRanks(nums);
        for(int i = 0;i<output.length;i++)
            System.out.print(output[i] + " ");
    }
    
    public String[] findRelativeRanks(int[] nums) {
        Integer[] index = new Integer[nums.length];
        
        for (int i = 0; i < nums.length; i++) {
            index[i] = i;
        }
        
        Arrays.sort(index, (a, b) -> (nums[b] - nums[a]));
//        Arrays.sort(index, new Comparator<Integer>() {
//
//            @Override
//            public int compare(Integer o1, Integer o2) {
//                return o1-o2;
//            }
//            
//        });
        
        String[] result = new String[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                result[index[i]] = "Gold Medal";
            }
            else if (i == 1) {
                result[index[i]] = "Silver Medal";
            }
            else if (i == 2) {
                result[index[i]] = "Bronze Medal";
            }
            else {
                result[index[i]] = (i + 1) + "";
            }
        }

        return result;
    }
}
