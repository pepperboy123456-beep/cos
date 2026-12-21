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
package dynamicprogramming.minimumpathsum_lc64.rev1;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class RecursiveDP {
    public static void main(String[] args) {
        int[][] a = {{1,2},{1,1}};
        
        RecursiveDP obj = new RecursiveDP();
        
        System.out.println(obj.minPathSum(a));
    }
    
    public int minPathSum(int[][] grid) {
        
        return minPathSum(grid, 0, 0, new Hashtable<String, Integer>());
    }
    
    public int minPathSum(int[][] grid, int i, int j, Hashtable<String, Integer> dp) {
        
        if(i >= grid.length || j >= grid[0].length)
            return Integer.MAX_VALUE;
        
        if(i == grid.length-1 && j == grid[0].length-1)
            return grid[grid.length-1][grid[0].length-1];
        
        if(dp.containsKey(i+"+"+j))
            return dp.get(i+"+"+j);
        
        int down = minPathSum(grid, i+1, j, dp);
        int right = minPathSum(grid, i, j+1, dp);
        
        if(right == Integer.MAX_VALUE && down == Integer.MAX_VALUE)
        {
            dp.put(i+"+"+j, Integer.MAX_VALUE);
            return Integer.MAX_VALUE;
        }
            
        if(right == Integer.MAX_VALUE)
        {
            dp.put(i+"+"+j, down + grid[i][j]);
            return down + grid[i][j];
        }
            
        if(down == Integer.MAX_VALUE)
        {
            dp.put(i+"+"+j, right + grid[i][j]);
            return right + grid[i][j];
        }
            
        dp.put(i+"+"+j, Math.min(right, down) + grid[i][j]);
        return Math.min(right, down) + grid[i][j];
    }
}
