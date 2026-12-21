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
package matrix.islandperimeter_lc463.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        int[][] grid = {{0,1,0,0},
                {1,1,1,0},
                {0,1,0,0},
                {1,1,0,0}};
        
        Solution obj = new Solution();
        
        System.out.println(obj.islandPerimeter(grid));
    }
    
    public int islandPerimeter(int[][] grid) {
        
        int islands = 0;
        int neighbors = 0;
        for(int i = 0;i<grid.length;i++)
        {
            for(int j = 0;j<grid[i].length;j++)
            {
                if(grid[i][j] == 1)
                {
                    islands++;
                    
                    if(i+1 < grid.length && grid[i+1][j] == 1)
                        neighbors++;
                    if(j+1 < grid[i].length && grid[i][j+1] == 1)
                        neighbors++;
                }
            }
        }
        
        return (islands*4) - (neighbors*2);
    }
}
