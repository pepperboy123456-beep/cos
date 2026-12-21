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
package math.minimummovestoequalarrayelements_lc453.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        int[] a = {1,2,3};
//        int[] a = {1,2147483647,2147483647};
        
        Practice obj = new Practice();
        
        System.out.println(obj.minMoves(a));
    }
    
    public int minMoves(int[] a)
    {
        int output = 0;
        
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<a.length;i++)
            min = Math.min(min, a[i]);
        
        for(int i = 0;i<a.length;i++)
            output += a[i]-min;
        
        return output;
    }
  
}
