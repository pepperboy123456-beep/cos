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

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class Recursive {
    public static void main(String[] args) {
        Recursive obj = new Recursive();
        
        System.out.println(obj.climbStairs(4));
    }
    
    public int climbStairs(int n) {
        return climbStairs(n, new Hashtable<>());    
    }
    
    public int climbStairs(int n, Hashtable<Integer, Integer> dp) {
        
        if(dp.containsKey(n))
            return dp.get(n);
        
        if(n == 0)
            return 1;
        
        if(n < 0)
            return 0;
        
        int one = climbStairs(n-1);
        int two = climbStairs(n-2);
        
        dp.put(n, one+two);
        return one+two;
    }
}
