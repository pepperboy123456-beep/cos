/*
 * Works.java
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

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        /*
         *  Pacific ~   ~   ~   ~   ~ 
       ~  1   2   2   3  (5) *
       ~  3   2   3  (4) (4) *
       ~  2   4  (5)  3   1  *
       ~ (6) (7)  1   4   5  *
       ~ (5)  1   1   2   4  *
          *   *   *   *   * Atlantic
         */
        int[][] matrix = { {1, 2},{4, 3} };
//        int[][] matrix = { {1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1}, {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4} };
//        int[][] matrix = {{1,1},{1,1},{1,1}};
        List<int[]> output = obj.pacificAtlantic(matrix);
        for(int i = 0;i<output.size();i++)
            System.out.println(output.get(i)[0]+","+output.get(i)[1]);
    }
    
    public List<int[]> pacificAtlantic(int[][] matrix)
    //public List<Position> pacificAtlantic(int[][] matrix)
    {        
        List<int[]> output = new ArrayList<>();
//        List<Position> output = new ArrayList<>();
        
        if(matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return output;
        
        HashSet<Position> pacific = new HashSet<>();
        HashSet<Position> atlantic = new HashSet<>();
        boolean[][] pacificVisited = new boolean[matrix.length][matrix[0].length];
        boolean[][] atlanticVisited = new boolean[matrix.length][matrix[0].length];
        for(int i = 0;i<matrix.length;i++)//vertical
        {
            pacific.add(new Position(i, 0));
            atlantic.add(new Position(i, matrix[0].length-1));
            pacificVisited[i][0] = true;
            atlanticVisited[i][matrix[0].length-1] = true;
        }
        for(int j = 0;j<matrix[0].length;j++)//horizontal
        {
            pacific.add(new Position(0, j));
            atlantic.add(new Position(matrix.length-1, j));
            pacificVisited[0][j] = true;
            atlanticVisited[matrix.length-1][j] = true;
        }
                     
        bfs(pacific, pacificVisited, matrix);
        bfs(atlantic, atlanticVisited, matrix);
        
        for(int i = 0;i<matrix.length;i++)
        {
            for(int j = 0;j<matrix[0].length;j++)
            {
                if( (pacificVisited[i][j] & atlanticVisited[i][j]) == true)
                    output.add(new int[]{i, j});
                
//                if( (pacificVisited[i][j] & atlanticVisited[i][j]) == true)
//                   output.add(new Position(i, j));
            }
        }
        
        return output;
    }
    
    public void bfs(HashSet<Position> al, boolean[][] visited, int[][] matrix)
    {
        Queue<Position> toDo = new LinkedList<>();
        toDo.addAll(al);
        while(toDo.size() > 0)
        {
            Position current = toDo.poll();
            
            Position left = new Position(current.i,(current.j)-1);
            Position right = new Position(current.i,(current.j)+1);
            Position up = new Position((current.i)-1,current.j);
            Position down = new Position((current.i)+1,current.j);
            
            if(isValid(matrix, visited, current, left))
            {
                toDo.add(left);
                visited[left.i][left.j] = true;
            }
            
            if(isValid(matrix, visited, current, right))
            {
                toDo.add(right);
                visited[right.i][right.j] = true;
            }
            
            if(isValid(matrix, visited, current, up))
            {
                toDo.add(up);
                visited[up.i][up.j] = true;
            }
            
            if(isValid(matrix, visited, current, down))
            {
                toDo.add(down);
                visited[down.i][down.j] = true;
            }
        }
    }
//    public void bfs(HashSet<Position> al, boolean[][] visited, int[][] matrix){
//        Queue<Position> queue = new LinkedList<>();
//        queue.addAll(al);
//        int n = matrix.length, m = matrix[0].length;
//        int[][]dir = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
//        while(!queue.isEmpty()){
//            Position cur = queue.poll();
//            for(int[] d:dir){
//                int x = cur.i+d[0];
//                int y = cur.j+d[1];
//                if(x<0 || x>=n || y<0 || y>=m || visited[x][y] || matrix[x][y] < matrix[cur.i][cur.j]){
//                    continue;
//                }
//                visited[x][y] = true;
//                queue.offer(new Position(x, y));
//            } 
//        }
//    }
    
//    public boolean isValid(int[][] matrix, boolean[][] visited, Position current, Position check)
//    {
//        if(check.i < 0 || check.i >= matrix.length || check.j < 0 || check.j >= matrix[0].length ||
//                matrix[check.i][check.j] > matrix[current.i][current.j] || visited[check.i][check.j] == true)
//            return false;
//        return true;
//    }
    
    public boolean isValid(int[][] matrix, boolean[][] visited, Position current, Position check)
    {
        return check.i >= 0 && check.j >= 0 && check.i < matrix.length && check.j < matrix[0].length && visited[check.i][check.j]==false
                && (matrix[check.i][check.j] >= matrix[current.i][current.j]);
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
