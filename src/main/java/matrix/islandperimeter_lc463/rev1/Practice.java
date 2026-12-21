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
public class Practice {
    public static void main(String[] args) {
        int[][] grid = {{0,1,0,0},
                {1,1,1,0},
                {0,1,0,0},
                {1,1,0,0}};
        
        Practice obj = new Practice();
        
        System.out.println(obj.islandPerimeter(grid));
    }
    
    public int islandPerimeter(int[][] grid) {
        
       int islands = 0;
       int neighbors = 0;
       
       for(int i = 0;i<grid.length;i++)
       {
           for(int j = 0;j<grid[0].length;j++)
           {
               if(grid[i][j] == 1)
               {
                   islands++;
                   
                   if(isNeighborIsland(grid, i+1, j))
                       neighbors++;
                   
                   if(isNeighborIsland(grid, i, j+1))
                       neighbors++;
               }
           }
       }
       
       return (islands*4) - (neighbors*2);
    }
    
    public boolean isNeighborIsland(int[][] grid, int i, int j)
    {
        if(i < grid.length && j < grid[0].length && grid[i][j] == 1)
            return true;
        return false;                    
    }
}
