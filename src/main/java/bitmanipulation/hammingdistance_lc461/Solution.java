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
package bitmanipulation.hammingdistance_lc461;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        int x = 1;//01
        int y = 2;//10
        
        Solution obj = new Solution();
        
        System.out.println(obj.hammingDistance(x, y));
    }
    
    public int hammingDistance(int x, int y) {
        return Integer.bitCount(x ^ y);
    }
}
