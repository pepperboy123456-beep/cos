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
package matrix.wallsandgates_lc286.rev2;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    private static final int WALL = -1;
    private static final int GATE = 0;
    private static final int EMPTY_ROOM = Integer.MAX_VALUE;

    public static void main(String[] args) {
//        int[][] rooms = { { EMPTY_ROOM, WALL, GATE, EMPTY_ROOM }, { EMPTY_ROOM, EMPTY_ROOM, EMPTY_ROOM, WALL },
//                { EMPTY_ROOM, WALL, EMPTY_ROOM, WALL },
//                { GATE, WALL, EMPTY_ROOM, EMPTY_ROOM } };
        
        int[][] rooms = { 
                { GATE, EMPTY_ROOM }, 
                { WALL, EMPTY_ROOM },
                { WALL, EMPTY_ROOM },
                { WALL, GATE },
                };

        Practice obj = new Practice();

        obj.wallsAndGates(rooms);
        obj.print(rooms);
    }
    
    public void wallsAndGates(int[][] rooms) {
        Queue<Cell> toDo = new LinkedList<>();
        
        for(int i = 0;i<rooms.length;i++)
        {
            for(int j = 0;j<rooms[0].length;j++)
            {
                if(rooms[i][j] == GATE)
                    toDo.add(new Cell(i, j));
            }
        }
        
        wallsAndGatesHelper(rooms, toDo);
    }
    
    public void wallsAndGatesHelper(int[][] rooms, Queue<Cell> toDo) {
        while(toDo.size() > 0)
        {
            Cell current = toDo.poll();
            
            Cell leftOfCurrent = new  Cell(current.i, current.j-1);
            if(isValid(rooms, leftOfCurrent.i, leftOfCurrent.j))
            {
                rooms[leftOfCurrent.i][leftOfCurrent.j] = rooms[current.i][current.j]+1;
                toDo.add(leftOfCurrent);
            }
            
            Cell rightOfCurrent = new  Cell(current.i, current.j+1);
            if(isValid(rooms, rightOfCurrent.i, rightOfCurrent.j))
            {
                rooms[rightOfCurrent.i][rightOfCurrent.j] = rooms[current.i][current.j]+1;
                toDo.add(rightOfCurrent);
            }
            
            Cell topOfCurrent = new  Cell(current.i-1, current.j);
            if(isValid(rooms, topOfCurrent.i, topOfCurrent.j))
            {
                rooms[topOfCurrent.i][topOfCurrent.j] = rooms[current.i][current.j]+1;
                toDo.add(topOfCurrent);
            }
            
            Cell bottomOfCurrent = new  Cell(current.i+1, current.j);
            if(isValid(rooms, bottomOfCurrent.i, bottomOfCurrent.j))
            {
                rooms[bottomOfCurrent.i][bottomOfCurrent.j] = rooms[current.i][current.j]+1;
                toDo.add(bottomOfCurrent);
            }
        }
    }
    
    public void print(int[][] a)
    {
        for (int i = 0; i < a.length; i++)
        {
            for (int j = 0; j < a[0].length; j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println("");
        }
    }
    
    public boolean isValid(int[][] rooms, int i, int j)
    {
        if(i == rooms.length || i < 0 || j == rooms[0].length || j < 0 || rooms[i][j] != EMPTY_ROOM)
            return false;
        return true;
    }
}

class Cell
{
    int i;
    int j;
    
    public Cell(int i, int j)
    {
        this.i = i;
        this.j = j;
    }
    
    @Override
    public String toString()
    {
        return "("+i+","+j+")";
    }
}
