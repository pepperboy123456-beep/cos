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
package graphs.surroundedregions_lc130.rev1;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    public static void main(String[] args) {
//        /*
//         *  X X X X
//            X O O X
//            O O O X
//            X O X X
//         */
//        char[][] board = {{'X','X','X','X'},{'X','O','O','X'},{'O','O','O','X'},{'X','O','X','X'}};
        
//        /*
//         *  X X X X
//            O O O X
//            O O X X
//            X O X X
//            X X X X
//         */
//        char[][] board = {{'X','X','X','X'},{'O','O','O','X'},{'O','O','X','X'},{'X','O','X','X'},{'X','X','X','X'}};
        
//        /*
//         *  O O O O
//            O X X O
//            O X X O
//            O X X O
//            O O O O
//         */
//        char[][] board = {{'O','O','O','O'},{'O','X','X','O'},{'O','X','X','O'},{'O','X','X','O'},{'O','O','O','O'}};
        
        /*
         *  X X X X
            X O O X
            X X O X
            X O X X
         */
        char[][] board = {{'X','X','X','X'},{'X','O','O','X'},{'X','X','O','X'},{'X','O','X','X'}};
        
        // random case
//        char[][] board = new char[10][10];
        
        Practice obj = new Practice();
        obj.solve(board);
    }
    
    public void solve(char[][] board)
    {
        if(board == null || board.length == 0 || board[0].length == 0)
            return;
        
        // adding boundary 0s to queue
        Queue<int[]> toDo = new LinkedList<>();
        for(int i = 0;i<board.length;i++)
        {
            for(int j = 0;j<board[0].length;j++)
            {
                if(i == 0 || i == board.length-1 || j == 0 || j == board[0].length-1)
                {                
                    if(board[i][j] == 'O')
                        toDo.add(new int[]{i, j});
                }
            }            
        }
        
        while(toDo.size() > 0)
        {
            int[] boundaryOrNeighborOfBoundary = toDo.poll();
            
            int i = boundaryOrNeighborOfBoundary[0];
            int j = boundaryOrNeighborOfBoundary[1];
            
            board[i][j] = '1';
            
            if(isValid(board, i, j-1))
                toDo.add(new int[]{i, j-1});
            if(isValid(board, i, j+1))
                toDo.add(new int[]{i, j+1});
            if(isValid(board, i-1, j))
                toDo.add(new int[]{i-1, j});
            if(isValid(board, i+1, j))
                toDo.add(new int[]{i+1, j});            
        }
        
        for(int i = 0;i<board.length;i++)
        {
            for(int j= 0;j<board[0].length;j++)
            {
                if(board[i][j] == 'O')
                    board[i][j] = 'X';
            }
        }
        
        for(int i = 0;i<board.length;i++)
        {
            for(int j= 0;j<board[0].length;j++)
            {
                if(board[i][j] == '1')
                    board[i][j] = 'O';
            }
        }
    }
    
    public boolean isValid(char[][] board, int i, int j)
    {
        if(i>=0 && j >=0 && i < board.length && j < board[0].length && (board[i][j] == 0))
            return true;
        return false;
    }
}
