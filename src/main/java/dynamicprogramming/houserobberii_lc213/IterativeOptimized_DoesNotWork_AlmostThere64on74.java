/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.houserobberii_lc213;

/**
 * @author aftabhassan
 *
 */
public class IterativeOptimized_DoesNotWork_AlmostThere64on74 {
    public static void main(String[] args) {
//        int[] nums = {2, 1, 1, 2};
//        int[] nums = {2, -1000, 5};
//        int[] nums = {3, 10, 4, 20, 5};
        int[] nums = {1,1,3,6,7,10,7,1,8,5,9,1,4,4,3};
        
        IterativeOptimized_DoesNotWork_AlmostThere64on74 obj = new IterativeOptimized_DoesNotWork_AlmostThere64on74();
        
        System.out.println(obj.rob(nums));
    }
    
    public int rob(int[] nums) {
        
        if(nums == null || nums.length == 0)
            return 0;
        
        State with = new State(0, false);
        State without = new State(0, false);
        
        for(int i = 0;i<nums.length;i++)
        {
            // saving backup for without part
            State prevWith = new State(with.val, with.firstHouseRobbed);
            
            // with part
            with.val = without.val + nums[i];
            if(i == 0)
                with.firstHouseRobbed = true;
            else
            {
                if(without.firstHouseRobbed == true)
                    with.firstHouseRobbed = true;
                else
                    with.firstHouseRobbed = false;
            }

            // without part
            if(prevWith.val == without.val)
            {
                if(prevWith.firstHouseRobbed == false || without.firstHouseRobbed == false)
                    without.firstHouseRobbed = false;
            }
            else if(prevWith.val > without.val)
            {
                if(prevWith.firstHouseRobbed == true)
                    without.firstHouseRobbed = true;
                else
                    without.firstHouseRobbed = false;
                without.val = prevWith.val;
            }
            else
            {
                without.val = without.val;
                without.firstHouseRobbed = without.firstHouseRobbed;
            }
        }
        
        // final
        if(with.val > without.val)
        {
            if(nums.length != 1 && with.firstHouseRobbed == true)
                with.val -= nums[nums.length-1];
            else
            {
                
            }
        }
        else
        {
            
        }
        
        // return
        return Math.max(with.val, without.val); 
    }
}


class State
{
    int val;
    boolean firstHouseRobbed;
    
    /**
     * 
     */
    public State(int val, boolean firstHouseRobbed) {
        this.val = val;
        this.firstHouseRobbed = firstHouseRobbed;
    }
}