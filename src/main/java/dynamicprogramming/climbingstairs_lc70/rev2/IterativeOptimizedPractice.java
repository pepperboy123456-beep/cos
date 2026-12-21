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
package dynamicprogramming.climbingstairs_lc70.rev2;

/**
 * @author aftabhassan
 *
 */
public class IterativeOptimizedPractice {
    public static void main(String[] args) {
        IterativeOptimizedPractice obj = new IterativeOptimizedPractice();
        
        System.out.println(obj.climbStairs(10));
    }
    
    public int climbStairs(int n) {
        if(n <= 0)
            return 0;
        
        int waysFromOneStepBack = 1;
        int waysFromTwoSteps = 1;
        int ways = 0;
        for(int i = 2;i<=n;i++)
        {
            ways = waysFromOneStepBack + waysFromTwoSteps;

            waysFromTwoSteps = waysFromOneStepBack;
            waysFromOneStepBack = ways;//since in the for loop
            //we're doing i++, so the previous i is 1 step behind current i, or what i will be upon increment
            
            /*
             * Aftab : README
             * Make sure you do the assignments in correct order. Below order is not okay.
             * 
             * waysFromOneStepBack = ways;
             * waysFromTwoSteps = waysFromOneStepBack;
             */
        }
        
        return ways; 
    }   
}
