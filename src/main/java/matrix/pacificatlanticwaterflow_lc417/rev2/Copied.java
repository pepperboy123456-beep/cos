/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package matrix.pacificatlanticwaterflow_lc417.rev2;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    int[][]dir = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
    
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        /*
         *  Pacific ~   ~   ~   ~   ~ 
       ~  1   2   2   3  (5) *
       ~  3   2   3  (4) (4) *
       ~  2   4  (5)  3   1  *
       ~ (6) (7)  1   4   5  *
       ~ (5)  1   1   2   4  *
          *   *   *   *   * Atlantic
         */
//        int[][] matrix = { {1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1}, {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4} };
        int[][] matrix = {{1,1},{1,1},{1,1}};
        System.out.println(obj.pacificAtlantic(matrix));
    }
    
    public List<Position> pacificAtlantic(int[][] matrix) {
        List<Position> res = new LinkedList<>();
        if(matrix == null || matrix.length == 0 || matrix[0].length == 0){
            return res;
        }
        int n = matrix.length, m = matrix[0].length;
        //One visited map for each ocean
        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];
        Queue<Position> pQueue = new LinkedList<>();
        Queue<Position> aQueue = new LinkedList<>();
        for(int i=0; i<n; i++){ //Vertical border
            pQueue.offer(new Position(i, 0));
            aQueue.offer(new Position(i, m-1));
            pacific[i][0] = true;
            atlantic[i][m-1] = true;
        }
        for(int i=0; i<m; i++){ //Horizontal border
            pQueue.offer(new Position(0, i));
            aQueue.offer(new Position(n-1, i));
            pacific[0][i] = true;
            atlantic[n-1][i] = true;
        }
        bfs(matrix, pQueue, pacific);
        bfs(matrix, aQueue, atlantic);
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(pacific[i][j] && atlantic[i][j])
                    res.add(new Position(i, j));
            }
        }
        return res;
    }
    public void bfs(int[][]matrix, Queue<Position> queue, boolean[][]visited){
        int n = matrix.length, m = matrix[0].length;
        while(!queue.isEmpty()){
            Position cur = queue.poll();
            for(int[] d:dir){
                int x = cur.i+d[0];
                int y = cur.j+d[1];
                if(x<0 || x>=n || y<0 || y>=m || visited[x][y] || matrix[x][y] < matrix[cur.i][cur.j]){
                    continue;
                }
                visited[x][y] = true;
                queue.offer(new Position(x, y));
            } 
        }
    }
    class Position
    {
        int i;
        int j;
        
        /**
         * 
         */
        public Position( int i, int j) {
            this.i = i;
            this.j = j;
        }
        
        @Override
        public String toString()
        {
            return "("+i+","+j+")";
        }
        
        @Override
        public int hashCode()
        {
            return i*17 + j*31;
        }
        
        @Override
        public boolean equals(Object o1)
        {
            Position p1 = (Position)o1;
            return this.i==p1.i && this.j==p1.j;
        }
    }
}
