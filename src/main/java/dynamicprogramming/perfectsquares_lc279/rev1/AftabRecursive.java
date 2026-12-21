/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.perfectsquares_lc279.rev1;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class AftabRecursive {
    public static void main(String[] args) {
        
    }
    
    public int numSquares(int n) {
        return numSquares(n, new Hashtable<Integer, Integer>());
    }
    
    public int numSquares(int n, Hashtable<Integer, Integer> dp) {
        
        if(n == 0)
            return 0;
        
        if(n < 0)
            return Integer.MAX_VALUE;
        
        if(dp.containsKey(n))
            return dp.get(n);
        
        int min = Integer.MAX_VALUE;
        for(int i = 1;i*i<=n;i++)
        {
            int rec = numSquares(n-(i*i), dp);
            if(rec != Integer.MAX_VALUE)
                min = Math.min(min, rec+1);
        }
        
        dp.put(n, min);
        return min;
    }
}
