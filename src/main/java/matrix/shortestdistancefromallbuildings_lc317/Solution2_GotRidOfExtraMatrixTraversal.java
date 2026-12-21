/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package matrix.shortestdistancefromallbuildings_lc317;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 * 
 * Thoughts
 * --------
 * Problem
 * 1. 0 is land, 1 is building, 2 is obstacle
 * 2. Problem is to find the land (0), that is at the shortest distance from all buildings (1)
 * 
 * Getting to the solution
 * 3. So, obviously the land you find has to be accessible/reachable from all buildings
 * 4. It should be the shortest distance
 * 
 * Algorithm
 * 5. Start from buildings(1) as opposed to starting from land(0), just as in 286. Walls and Gates
 * 6. From each of the buildings (1), find the distance to the accessible lands
 *    Have a mechanism of conveying the lands that are accessible from this building
 * 7. When you have done bfs from the last building, look at the ones that were accessible from all buildings,
 *    and find the one at the shortest distance from all.
 */
public class Solution2_GotRidOfExtraMatrixTraversal {
    
    public enum CellType {
        EMPTY_LAND,
        BUILDING,
        OBSTACLE
    }
    
    public static void main(String[] args) {
        /*
         *  1 - 0 - 2 - 0 - 1
            |   |   |   |   |
            0 - 0 - 0 - 0 - 0
            |   |   |   |   |
            0 - 0 - 1 - 0 - 0
         */
        int[][] a = { {1, 0, 2, 0, 1}, {0, 0, 0, 0, 0}, {0, 0, 1, 0, 0} };
        
        Solution2_GotRidOfExtraMatrixTraversal obj = new Solution2_GotRidOfExtraMatrixTraversal();
        
        System.out.println(obj.shortestDistance(a));
    }
    
    public int shortestDistance(int[][] grid) {
        int walk = 0;
        int[][] dist = new int[grid.length][grid[0].length];
        int depth = 0;
        int shortestDistance = Integer.MAX_VALUE;
      
        for(int i = 0;i<grid.length;i++)
        {
            for(int j = 0;j<grid[0].length;j++)
            {
                if(grid[i][j] == getCellCode(CellType.BUILDING))
                {
                    // depth always starts from 0, obviously
                    shortestDistance = Integer.MAX_VALUE;
                    int ret = bfs(grid, walk--, dist, i, j, depth);
                    shortestDistance = Math.min(shortestDistance, ret);
                }
            }
        }
             
        return (shortestDistance==Integer.MAX_VALUE)?-1:shortestDistance;
    }
    
    /*
     * @param
     * i : i index of building
     * j : j index of building
     * grid : original input + visited
     * dist : measuring distance
     */
    public int bfs(int[][] grid, int walk, int[][] dist, int i, int j, int depth)
    {
        Queue<int[]> toDo = new LinkedList<>();
        toDo.add(new int[]{i, j});
        int shortestDistance = Integer.MAX_VALUE;
                
        while(toDo.size() > 0)
        {
            // Once you cover the nodes in the current depth, and before going to nodes in the next depth (children)
            // you need to 
            // a. increment depth and,
            // b. compute the number of neighbors in the next depth
            int nodesInCurrentLevel = toDo.size();
            depth++; // Initially for every building-iteration of bfs, depth is 0. For each neighbor/depth round, depth++
            for(int k = 0;k<nodesInCurrentLevel;k++)
            {
                int[] cell = toDo.poll();
                
                int[] left = new int[]{cell[0],cell[1]-1};
                if(isValid(left, grid, walk))
                {
                    includeInSystem(toDo, grid, dist, walk, left, depth);
                    shortestDistance = Math.min(shortestDistance, dist[left[0]][left[1]]);
                }
                    
                int[] right = new int[]{cell[0],cell[1]+1};
                if(isValid(right, grid, walk))
                {
                    includeInSystem(toDo, grid, dist, walk, right, depth);
                    shortestDistance = Math.min(shortestDistance, dist[right[0]][right[1]]);
                }
                    
                int[] up = new int[]{cell[0]-1,cell[1]};
                if(isValid(up, grid, walk))
                {
                    includeInSystem(toDo, grid, dist, walk, up, depth);
                    shortestDistance = Math.min(shortestDistance, dist[up[0]][up[1]]);
                }
                    
                int[] down = new int[]{cell[0]+1,cell[1]};
                if(isValid(down, grid, walk))
                {
                    includeInSystem(toDo, grid, dist, walk, down, depth);
                    shortestDistance = Math.min(shortestDistance, dist[down[0]][down[1]]);
                }
            }
        }
        
        return shortestDistance;
    }
    
    /*
     * System is basically three things - q, grid, dist
     * This method does three things
     * 1. Adds to queue
     * 2. Updates grid with visited/walk value
     * 3. Updates distance
     */
    public void includeInSystem(Queue<int[]> q, int[][] grid, int[][] dist, int walk, int[] cell, int depth)
    {
        grid[cell[0]][cell[1]] = walk-1;
        dist[cell[0]][cell[1]] += depth;
        q.add(cell);
    }
    
    /*
     * grid[i][j] == walk condition is necessary, because,
     * In the first iteration (first building seen in for loop), you want to set all 0(EMPTY_LAND) neighbors of a 
     * building/cells reachable from a building to -1 (walk -1). So walk == 0 in this case
     * 
     * In the second iteration (second building seen in for loop), you want to set all -1(only cells covered by previous
     * iteration) neighbors of a building/cells reachable from a building to -2 (walk -1). So walk == -1 in this case
     * 
     * In the third iteration (third building seen in for loop), you want to set all -2(only cells covered by previous
     * iteration) neighbors of a building/cells reachable from a building to -3 (walk -1). So walk == -2 in this case
     */
    public boolean isValid(int[] cell, int[][] grid, int walk)
    {
        int i = cell[0];
        int j = cell[1];
        
        if(i >= 0 && i<grid.length && j >=0 && j<grid[0].length && grid[i][j] == walk)
            return true;
        return false;
    }
    
    public int getCellCode(CellType cellType)
    {
        switch(cellType)
        {
        case EMPTY_LAND:
            return 0;
        case BUILDING:
            return 1;
        case OBSTACLE:
            return 2;
        default:
            return 3;
        }
    }
}
