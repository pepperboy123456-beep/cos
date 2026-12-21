/*
 * RecursiveNonPolynomial.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.burstballoons_lc312;

/**
 * @author aftabhassan
 *
 */
public class CopiedMemoization {
    public static void main(String[] args) {
        int[] nums = {3, 1, 5, 8};
//        int[] nums = {3, 1};
        
        CopiedMemoization obj = new CopiedMemoization();
        
        System.out.println(obj.maxCoins(nums));
    }
    
    public int maxCoins(int[] iNums)
    {
        int[] nums = new int[iNums.length + 2];
        int n = 1;
        for (int x : iNums)
        {
            if (x > 0)
                nums[n++] = x;
        }
        nums[0] = nums[n++] = 1;

        int[][] memo = new int[n][n];
        return burst(memo, nums, 0, n - 1);
    }

    public int burst(int[][] memo, int[] nums, int left, int right)
    {
        if (left + 1 == right)
            return 0;
        if (memo[left][right] > 0)
            return memo[left][right];
        int ans = 0;
        for (int i = left + 1; i < right; ++i)
        {
            int recLeft = burst(memo, nums, left, i);
            int recRight = burst(memo, nums, i, right);
            ans = Math.max(ans, (nums[left]*nums[i] *nums[right]) + recLeft + recRight); 
        }
            
        memo[left][right] = ans;
        return ans;
    }
}
