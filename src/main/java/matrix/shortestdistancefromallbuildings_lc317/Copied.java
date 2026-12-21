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
 */
// Next : Do this https://leetcode.com/problems/best-meeting-point/#/description
public class Copied {
    
    int[] delta = {0, 1, 0, -1, 0};
    int minDist = -1; // good to initialize to -1, since the problem states that,
    //If it is not possible to build such house according to the above rules, return -1.

    public static void main(String[] args) {
        /*
         *  1 - 0 - 2 - 0 - 1
            |   |   |   |   |
            0 - 0 - 0 - 0 - 0
            |   |   |   |   |
            0 - 0 - 1 - 0 - 0
         */
//        int[][] a = { {1, 0, 2, 0, 1}, {0, 0, 0, 0, 0}, {0, 0, 1, 0, 0} };
        
        /*
         * 1 2 0
         * 0 1 2
         * 0 1 0
         */
//        int[][] a = { {1, 2, 0}, {0, 1, 2}, {0, 1, 0} };
        
        /*
         * 1 2 0
         * 0 1 2
         */
        int[][] a = { {1, 2, 0}, {0, 1, 2} };
        
        Copied obj = new Copied();
        
        System.out.println(obj.shortestDistance(a));
    }
    
    public int shortestDistance(int[][] grid) 
    {
        if (grid == null || grid.length == 0 || grid[0].length == 0)
            return minDist;
        
        int m = grid.length, n = grid[0].length;
        int[][] dist = new int[m][n];
        int walk = 1;
        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (grid[i][j] == 1)
                    bfs(i, j, --walk, grid, dist);
            }
        }
        
        return minDist;
    }

    private void bfs(int i, int j, int walk, int[][] grid, int[][] dist)
    {
        minDist = -1;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i, j});
        int depth = 0;
        while (!q.isEmpty())
        {
            depth++;
            int len = q.size();
            for (int k = 0; k < len; k++)
            {
                int[] pos = q.poll();
                for (int d = 0; d < 4; d++)
                {
                    int r = pos[0] + delta[d];
                    int c = pos[1] + delta[d + 1];
                    
                    // grid[r][c] == walk condition ensures that this cell was covered by the previous 1 too
                    if (r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] == walk)
                    {
                        grid[r][c] = walk - 1;
                        dist[r][c] += depth;
                        
                        // minDist == -1 is the initialization, so if first time cell is encountered, blindly assign to 
                        // minDist, otherwise always look for smaller
                        // It is necessary that this minDist check is inside this if condition, to ensure that we're
                        // measuring distance of only those cells which are reachable from buildings
                        if (minDist < 0 || minDist > dist[r][c])
                        {
                            minDist = dist[r][c];
                        }
                        q.offer(new int[]{r, c});
                    }
                }
            }
        }
    }
    
    public void printQueue(Queue<int[]> q)
    {
//        Queue<int[]> qTemp = new LinkedList<>();
//        qTemp.addAll(q);
//        while(qTemp.size() > 0)
//        {
//            int[] entry = qTemp.poll();
//            System.out.println("(" + entry[0] + "," + entry[1] + ")");
//        }
        
        System.out.println("-----------------------------------------");
        for(int[] entry : q)
        {
            System.out.println("(" + entry[0] + "," + entry[1] + ")");
        }
        System.out.println("-----------------------------------------");
    }
}
