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
package dynamicprogramming.uniquebinarysearchtrees_lc96.rev1;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class Recursive_TLE {
    public static void main(String[] args) {
        Recursive_TLE obj = new Recursive_TLE();
        
        System.out.println(obj.numTrees(5));
    }
    
    public int numTrees(int n) {
        return numTrees(n, new Hashtable<>());
    }
    
    public int numTrees(int n, Hashtable<Integer, Integer> dp) {
        
        if(dp.containsKey(n))
            return dp.get(n);
        
        if(n == 0 || n == 1)
            return 1;
        
        int children = n-1;
        int trees = 0;
        for(int i = 0;i<=children;i++)
        {
            trees += numTrees(i) * numTrees(children-i);
        }
        
        dp.put(n, trees);
        return trees;
    }
}
