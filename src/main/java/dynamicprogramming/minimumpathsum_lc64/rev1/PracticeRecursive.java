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

/**
 * @author aftabhassan
 *
 */
public class PracticeRecursive {
    public static void main(String[] args) {
        int[][] a = {{1,2},{1,1}};
        
        PracticeRecursive obj = new PracticeRecursive();
        
        System.out.println(obj.minPathSum(a));
    }
    
    public int minPathSum(int[][] grid) {       
        if(grid == null || grid.length == 0 || grid[0].length == 0)
            return 0;
        
        return minPathSum(grid, grid.length-1, grid[0].length-1);//because this is what you want to reach
    }
    
    public int minPathSum(int[][] grid, int i, int j) {
        if(i < 0 || j < 0)
            return Integer.MAX_VALUE;
        
        if(i == 0 && j == 0)
            return grid[i][j];
        
        int left = minPathSum(grid, i, j-1);
        int top = minPathSum(grid, i-1, j);
        
        if(left == Integer.MAX_VALUE && top == Integer.MAX_VALUE)
            return Integer.MAX_VALUE;
        
        if(left == Integer.MAX_VALUE)
            return top + grid[i][j];
        
        if(top == Integer.MAX_VALUE)
            return left + grid[i][j];
        
        return Math.min(left, top) + grid[i][j];
    }
    
}
