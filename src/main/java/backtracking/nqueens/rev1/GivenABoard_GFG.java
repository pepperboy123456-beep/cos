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
package backtracking.nqueens.rev1;

/**
 * @author aftabhassan
 *
 */
public class GivenABoard_GFG {
    
    int numberOfPossibleCombinations = 0;
            
    public static void main(String[] args) {
        int n = 8;
        
        int[][] board = new int[n][n];
        
        GivenABoard_GFG obj = new GivenABoard_GFG();
        
        obj.solveNQueens(board, 0);
        System.out.println("count == " + obj.numberOfPossibleCombinations);
    }
    
    public void solveNQueens(int[][] board, int row)
    {
        if(row == board.length)
        {
            numberOfPossibleCombinations++;
            print(board);
            return;
        }

        for(int col = 0;col<board[0].length;col++)
        {
            board[row][col] = 1;
            
            if(isValid(board, col, row))
                solveNQueens(board, row+1);
            
            board[row][col] = 0;
        }            
    }
    
    // check if a column has more than one queens
    // check if a diagonal has more than one queens
    /*
     * AFTAB : README : No need to check if the same row has multiple values,
     * since we're only setting one queen for a row.
     * As soon as we set, we either call the next frame, and set for next row.
     * But if we're trying out a different combination for the same row, using the for loop, then, prior to
     * setting it, we unset it using the backtrack statement board[row][col] = 0;
     */
    public boolean isValid(int[][] board, int col, int row)
    {
        int queenCount = 0;
        
        // checking column
        for(int i = 0;i<=row;i++)
        {
            if(board[i][col] == 1)
                queenCount++;
            if(queenCount > 1)
                return false;
        }
        
        // checking diagonal
        for(int i = 0;i<=row;i++)
        {
            for(int j = 0;j<board[0].length;j++)
            {
                if(board[i][j] == 1)
                {
                    if( (i!=row) && (j!=col) && Math.abs((i-row)) == Math.abs((j-col)))
                        return false;
                }
            }
        }
        
        return true;
    }
    
    public void print(int[][] board)
    {
        for(int i = 0;i<board.length;i++)
        {
            for(int j = 0;j<board[0].length;j++)
                System.out.print(board[i][j] + " ");
            
            System.out.println("");
        }
        System.out.println("");
    }
}

