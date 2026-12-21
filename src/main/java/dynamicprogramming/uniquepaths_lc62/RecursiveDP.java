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
package dynamicprogramming.uniquepaths_lc62;

import java.util.Hashtable;

/**
 * @author aftabhassan
 * README : Aftab
 * Actually this works, only because the problem is symmetric.
 * It should actually be
 * return uniquePaths(m-1, n-1, m-1, n-1);
 * 
 * AND
 * 
 * if(i < 0 || j < 0)
 *      return 0;
 * if(i == 0 && j == 0)
 *      return 1;
 *      
 * In DP recursive
 * ---------------     
 * Really, in DP recursive, I feel, you should start from the state you're trying to accomplish
 * which is (m-1, n-1)
 * Because (m-1, n-1) only depends on (m-1, n-2) + (m-2, n-1), which in turn depends on something
 * which all the way depends back to (0, 0)
 * 
 * In Iterative
 * ------------
 * Whereas, in iterative, you start from (0,0), and everything you do, is trying to populate
 * (m-1, n-2) and (m-2, n-1), which in turn gives you the answer for (m-1, n-1)
 * 
 * But either way, we agree, that, to populate (m-1, n-1), you need to find answers to
 * (m-1, n-2) and (m-2, n-1)
 */
public class RecursiveDP {
    public static void main(String[] args) {
        RecursiveDP obj = new RecursiveDP();
        
        System.out.println(obj.uniquePaths(3, 3));
    }
    
    public int uniquePaths(int m, int n) {
        if(m < 1 || n < 1)
            return 0;
        
        return uniquePaths(0, 0, m-1, n-1, new Hashtable<>());
    }
    
    public int uniquePaths(int i, int j, int m, int n, Hashtable<String, Integer> dp) {
        
        if(dp.containsKey(i+","+j))
            return dp.get(i+","+j);
        if(i > m || j > n)
            return 0;
        if(i == m && j == n)
            return 1;
        int right = uniquePaths(i, j+1, m, n, dp);
        int down = uniquePaths(i+1, j, m, n, dp);
        
        dp.put(i+","+j, right+down);
        return dp.get(i+","+j);
    }
}
