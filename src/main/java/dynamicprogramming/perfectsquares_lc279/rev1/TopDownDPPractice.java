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
public class TopDownDPPractice {
    public static void main(String[] args) {
        
    }
    
    public int numSquares(int n) {
        return numSquares(n, new Hashtable<>());
    }
    
    public int numSquares(int n, Hashtable<Integer, Integer> dp) {
        
        if(n < 0)
            return -1;
                
        if(dp.containsKey(n))
            return dp.get(n);
        
        if(n == 0)
            return 0;
        
        int min = -1;
        for(int i = 1;i<= Math.sqrt(n);i++)
        {
            int reci = numSquares(n-i*i);
            if(min == -1 || (reci != -1 && reci < min))
                min = reci;
        }
        
        dp.put(n, min+1);
        return dp.get(n);
    }
}
