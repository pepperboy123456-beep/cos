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
public class Solution {
    public static void main(String[] args) {
        int[] a = {1,2,3};
//        int[] a = {1,2147483647,2147483647};
        
        Solution obj = new Solution();
        
        System.out.println(obj.minMoves(a));
    }
    
    public int minMoves(int[] a) {
        int output = 0;
        
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<a.length;i++)
            min = Math.min(min, a[i]);
               
        for(int i = 0;i<a.length;i++)
            output += a[i]-min;
        
        return output;
    }
    
    // THOUGHT 1 : This solution fails leetcode, but I think, this also works,
    // because, say you had a condition like
    // int[] a = {1,2147483647,2147483647};
    // then the original method minMoves would also fail.
    //
    // THOUGHT 2 : Nope, leetcode is right. This solution does not work,
    // because, the question states, "a move is incrementing n - 1 elements by 1."
    // In this method, we're increasing n-1 elements to 1
    public int minMovesAliter(int[] a) {
        int output = 0;
        
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<a.length;i++)
            max = Math.max(max, a[i]);
            
        for(int i = 0;i<a.length;i++)
            output += max-a[i];
        
        return output;
    }
}
