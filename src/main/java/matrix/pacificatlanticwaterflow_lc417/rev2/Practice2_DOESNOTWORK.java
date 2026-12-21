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
public class Practice2_DOESNOTWORK {
    public static void main(String[] args) {
        Practice2_DOESNOTWORK obj = new Practice2_DOESNOTWORK();
        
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
    
    public List<int[]> pacificAtlantic(int[][] matrix) {
                       
        List<int[]> output = new ArrayList<>();
        
        if(matrix == null || matrix.length == 0)
            return output;
        
        HashSet<Position> pacificCovered = new HashSet<>();
        HashSet<Position> atlanticCovered = new HashSet<>();
        Queue<Position> pacificToDo = new LinkedList<>();
        Queue<Position> atlanticToDo = new LinkedList<>();
        HashSet<Position> pacificVisited = new HashSet<>();
        HashSet<Position> atlanticVisited = new HashSet<>();
        // add top row for pacific and bottom row for atlantic
        for(int i = 0;i<matrix[0].length;i++)
        {
            pacificToDo.add(new Position(0, i));
            pacificVisited.add(new Position(0, i));
            pacificCovered.add(new Position(0, i));
            
            atlanticToDo.add(new Position(matrix.length-1, i));
            atlanticVisited.add(new Position(matrix.length-1, i));
            atlanticCovered.add(new Position(matrix.length-1, i));
        }
        // add left row for pacific and right row for atlantic
        for(int i = 0;i<matrix.length;i++)
        {
            pacificToDo.add(new Position(i, 0));
            pacificVisited.add(new Position(i, 0));
            pacificCovered.add(new Position(i, 0));
            
            atlanticToDo.add(new Position(i, matrix[0].length-1));
            atlanticVisited.add(new Position(i, matrix[0].length-1));
            atlanticCovered.add(new Position(i, matrix[0].length-1));
        }
        
        // do bfs
        bfs(matrix, pacificToDo, pacificVisited, pacificCovered);
        bfs(matrix, atlanticToDo, atlanticVisited, atlanticCovered);
        
        // finding inner join
        for(Position o : pacificCovered)
        {
            if(atlanticCovered.contains(o))
                output.add(new int[]{o.i,o.j});
        }
        return output;
    }
    
    public void bfs(int[][] matrix, Queue<Position> toDo, HashSet<Position> visited, HashSet<Position> coveredSet)
    {
        while(toDo.size() > 0)
        {
            Position covered = toDo.poll();
            int i = covered.i;
            int j = covered.j;
            
            Position left = new Position(i, j-1);
            Position right = new Position(i, j+1);
            Position up = new Position(i-1, j);
            Position down = new Position(i+1, j);
            
            if(isValid(matrix, covered, left) && !visited.contains(left))
            {
                coveredSet.add(left);
                visited.add(left);
                toDo.add(left);
            }
            
            if(isValid(matrix, covered, right) && !visited.contains(right))
            {
                coveredSet.add(right);
                visited.add(right);
                toDo.add(right);
            }
            
            if(isValid(matrix, covered, up) && !visited.contains(up))
            {
                coveredSet.add(up);
                visited.add(up);
                toDo.add(up);
            }
            
            if(isValid(matrix, covered, down) && !visited.contains(down))
            {
                coveredSet.add(down);
                visited.add(down);
                toDo.add(down);
            }
        }
    }
    
    public boolean isValid(int[][] matrix, Position current, Position check)
    {
        return check.i >= 0 && check.j >= 0 && check.i < matrix.length && check.j < matrix[0].length
                && (matrix[check.i][check.j] >= matrix[current.i][current.j]);
    }
    
    class Position
    {
        int i;
        int j;
        
        public Position(int i, int j)
        {
            this.i = i;
            this.j = j;
        }
        
        @Override
        public String toString()
        {
            return "("+i+","+j+")";
        }
        
        @Override
        public boolean equals(Object o1)
        {
            Position position = (Position)o1;
            return ((this.i == position.i) && (this.j == position.j));
        }
        
        @Override
        public int hashCode()
        {
            return i*17 + j*31;
        }
    }
}
