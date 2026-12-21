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

/**
 * @author aftabhassan
 *
 */
public class Aftab_WorksAllCasesIncludingSO {
    
    public static void main(String[] args) {
        /*
         *  O X X X X X
            O X O X X X
            O O X O O O
            X X O X X X
            X X O X X X
         */
        char[][] board = {{'O', 'X', 'X', 'X', 'X', 'X'}, {'O', 'X', 'O', 'X', 'X', 'X'}, {'O', 'O', 'X', 'O', 'O', 'O'},
                {'X', 'X', 'O', 'X', 'X', 'X'}, {'X', 'X', 'O', 'X', 'X', 'X'}};
        Aftab_WorksAllCasesIncludingSO obj = new Aftab_WorksAllCasesIncludingSO();
        
        System.out.println("Before");
        obj.print( board );
        
        obj.solve(board);
        
        System.out.println("");
        System.out.println("After");
        obj.print( board );
    }
    
    public void solve(char[][] board) {
        
        if(board == null || board.length == 0 || board[0].length == 0)
            return;
        
        // Step 1 - set boundary and it's neighbors which are 'O' to '1' 
        // going down - check column first and last column 
        for(int i = 0;i<board.length;i++)
        {
            if(board[i][0] == 'O')
            {
                boundaryAndNeighborZerosMakeOnes(board, i, 0);
            }
            
            if( board[i][board[0].length-1] == 'O' )
            {
                boundaryAndNeighborZerosMakeOnes(board, i, board[0].length-1);
            }
        }
        
        // going right - check first and last row
        for(int j = 0;j<board[0].length;j++)
        {
            if(board[0][j] == 'O')
            {
                boundaryAndNeighborZerosMakeOnes(board, 0, j);
            }
            
            if( board[board.length-1][j] == 'O' )
            {
                boundaryAndNeighborZerosMakeOnes(board, board.length-1, j);
            }
        }
        
        // Step 2 - set all the remaining Os to Xs since they are not boundary or boundary-adjacent nodes
        for(int i = 0;i<board.length;i++)
        {
            for(int j = 0;j<board[0].length;j++)
            {
                if(board[i][j] == 'O')
                    board[i][j] = 'X';
            }
        }
        
        // Step 3 - turn all the 1s back to Os
        for(int i = 0;i<board.length;i++)
        {
            for(int j = 0;j<board[0].length;j++)
            {
                if(board[i][j] == '1')
                    board[i][j] = 'O';
            }
        }
    }
     
    public void boundaryAndNeighborZerosMakeOnes(char[][] board, int i, int j)
    {
        if(i < 0 || i >= board.length || j < 0 || j >=board[0].length || board[i][j]!='O')
            return;
        
        board[i][j] = '1';
        
        if(j-1 != 0)
            boundaryAndNeighborZerosMakeOnes(board, i, j-1);// left
        
        if(j+1 != board[0].length-1)
            boundaryAndNeighborZerosMakeOnes(board, i, j+1);// right
        
        if(i-1 != 0)
            boundaryAndNeighborZerosMakeOnes(board, i-1, j);// up
        
        if(i+1 != board.length-1)
            boundaryAndNeighborZerosMakeOnes(board, i+1, j);// down
    }
    
    public void print(char[][] board)
    {
        for(int i = 0;i<board.length;i++)
        {
            for(int j = 0;j<board[0].length;j++)
            {
                System.out.print(board[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
