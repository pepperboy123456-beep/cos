/*
 * Iterative.java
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

/**
 * @author aftabhassan
 * http://www.programcreek.com/2014/05/leetcode-unique-binary-search-trees-java/
 * README : Aftab : In this problem, n==0, 1 is the accepted answer. If you have no nodes, then there is 1 binary tree
 */
public class IterativePractice {
    public static void main(String[] args) {
        IterativePractice obj = new IterativePractice();
        
        System.out.println(obj.numTrees(2));
    }
    
    public int numTrees(int n) {
        
        int[] dp = new int[n+1];//n+1 because dp[n] will be the answer
        
        dp[0] = 1;
        dp[1] = 1;
        
        for(int i = 2;i<=n;i++)
        {
            int children = i-1;
            for(int l = 0;l<=children;l++)//left children could vary from 0 to children
            {
                dp[i] += dp[l] * dp[children-l];
            }
        }
        
        return dp[n];
    }
}
