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
package matrix.themaze_lc490;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        int[][] a = { {0, 0, 1, 0, 0}, {0, 0, 0, 0, 0}, {0, 0, 0, 1, 0}, {1, 1, 0, 1, 1}, {0, 0, 0, 0, 0} };
        int[] start = {0, 4};
//        int[] destination = {4, 4};
        int[] destination = {3, 2};
        
        System.out.println(obj.hasPath(a, start, destination));
    }
    
    public boolean hasPath(int[][] maze, int[] start, int[] destination) {
        int m = maze.length, n = maze[0].length;
        boolean[][] visited = new boolean[m][n];
        int[] dx = new int[]{0, -1, 0, 1};
        int[] dy = new int[]{1, 0, -1, 0};
        
        // queue contains either a.start point, or b.closest cell to a wall hit
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(start);
        visited[start[0]][start[1]] = true;
        
        while (!queue.isEmpty())
        {
            int[] curPos = queue.poll();
            if (curPos[0] == destination[0] && curPos[1] == destination[1])
            {
                return true;
            }
            // for a given wall - have to try all four direction until it hits the wall
            for (int direction = 0; direction < 4; direction++)
            {
                int nx = curPos[0], ny = curPos[1];
                
                // && maze[nx][ny] == 0 : because it won't stop rolling until hitting a wall
                while (nx >= 0 && nx < m && ny >= 0 && ny < n && maze[nx][ny] == 0)
                {
                    nx += dx[direction];
                    ny += dy[direction];
                }
                
                // back one step
                nx -= dx[direction];
                ny -= dy[direction];
                
                // only a closest-cell-to-wall already visited, is marked as visited
                // it's okay, to visit other normal(0) cells multiple times
                if (!visited[nx][ny])
                {
                    visited[nx][ny] = true;
                    queue.offer(new int[]{nx, ny});
                }
            }
        }
        return false;
    }
}

class Point {
    int x,y;
    public Point(int _x, int _y) {x=_x;y=_y;}
}
