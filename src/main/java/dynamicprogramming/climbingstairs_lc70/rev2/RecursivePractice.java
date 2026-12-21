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
public class RecursivePractice {
    public static void main(String[] args) {
        RecursivePractice obj = new RecursivePractice();
        
        System.out.println(obj.climbStairs(4));
    }
    
    public int climbStairs(int n) {
        if(n==0)
            return 1;
        if(n<0)
            return 0;
        
        int one = climbStairs(n-1);
        int two = climbStairs(n-2);
        
        return one+two;
    }
    
    
}
