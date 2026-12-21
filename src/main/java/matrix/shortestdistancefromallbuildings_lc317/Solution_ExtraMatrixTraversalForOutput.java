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
public class Solution_ExtraMatrixTraversalForOutput {
    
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
        
        Solution_ExtraMatrixTraversalForOutput obj = new Solution_ExtraMatrixTraversalForOutput();
        
        System.out.println(obj.shortestDistance(a));
    }
    
    public int shortestDistance(int[][] grid) {
        int shortestDistance = Integer.MAX_VALUE;
        int walk = 0;
        int[][] dist = new int[grid.length][grid[0].length];
        int depth = 0;
      
        for(int i = 0;i<grid.length;i++)
        {
            for(int j = 0;j<grid[0].length;j++)
            {
                if(grid[i][j] == getCellCode(CellType.BUILDING))
                {
                    // depth always starts from 0, obviously
                    bfs(grid, walk--, dist, i, j, depth);
                }
            }
        }
        
        for(int i = 0;i<grid.length;i++)
        {
            for(int j = 0;j<grid[0].length;j++)
            {
                if(grid[i][j] == walk)//since you're doing walk-1, so even after the last iteration, it does an additional decrement
                {
                    shortestDistance = Math.min(shortestDistance, dist[i][j]);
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
     * 
     * Note : dist[cell[0]][cell[1]] += depth because, for every node, we start the distance from 0
     * Usually, in bfs template, the distance is just incremented, that is, +1 from the previous iteration
     * But here, since each 1 node is a separate question almost, you need to do
     * dist[cell[0]][cell[1]] += depth; as opposed to
     * dist[cell[0]][cell[1]] ++;
     */
    public void bfs(int[][] grid, int walk, int[][] dist, int i, int j, int depth)
    {
        Queue<int[]> toDo = new LinkedList<>();
        toDo.add(new int[]{i, j});
                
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
                }
                    
                int[] right = new int[]{cell[0],cell[1]+1};
                if(isValid(right, grid, walk))
                {
                    includeInSystem(toDo, grid, dist, walk, right, depth);
                }
                    
                int[] up = new int[]{cell[0]-1,cell[1]};
                if(isValid(up, grid, walk))
                {
                    includeInSystem(toDo, grid, dist, walk, up, depth);
                }
                    
                int[] down = new int[]{cell[0]+1,cell[1]};
                if(isValid(down, grid, walk))
                {
                    includeInSystem(toDo, grid, dist, walk, down, depth);
                }
            }
        }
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
