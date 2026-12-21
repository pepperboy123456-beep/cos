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
public class Copied {
    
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
        
        System.out.println("Given a 2D board containing 'X' and 'O' (the letter O), capture all regions surrounded by 'X'.A region is captured by flipping all 'O's into 'X's in that surrounded region.");
        Copied obj = new Copied();
        
//        for(int i = 0;i<10000;i++)
//        {
//            System.out.println(i);
            
            System.out.println("Before");
            obj.generateRandom(board);
            obj.print( board );
            
            obj.solve(board);
            
            System.out.println("");
            System.out.println("After");
            obj.print( board );
//        }

    }
    
    // Any 'O' connected to a boundary can't be turned to 'X', so the algorithm follows
    
//    Step 1 : First, check the four border of the matrix. If the element is 'O', alter it and all its neighbor 'O' elements to '1'.
//    Step 2 : Then ,alter all the 'O' to 'X'
//    Step 3 : At last,alter all the '1' to 'O'
    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0)
            return;

        int m = board.length, n = board[0].length;
        //Any 'O' connected to a boundary can't be turned to 'X', so ...
        //Start from first and last column, turn 'O' to '*'.
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O')
                boundaryDFS(board, i, 0);
            if (board[i][n-1] == 'O')
                boundaryDFS(board, i, n-1); 
        }
        //Start from first and last row, turn '0' to '*'
        for (int j = 0; j < n; j++) {
            if (board[0][j] == 'O')
                boundaryDFS(board, 0, j);
            if (board[m-1][j] == 'O')
                boundaryDFS(board, m-1, j); 
        }
        //post-prcessing, turn 'O' to 'X', '*' back to 'O', keep 'X' intact.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O')
                    board[i][j] = 'X';
                else if (board[i][j] == '*')
                    board[i][j] = 'O';
            }
        }
    }
    
    // Does not work because when called from main, the elements on the last row do not get set
//  //Use DFS algo to turn internal however boundary-connected 'O' to '*';
//    private void boundaryDFS(char[][] board, int i, int j) {
//        
//        if(i <=0 || j <=0 || i >= board.length - 1 || j >= board[0].length - 1 || board[i][j] != 'O')
//            return;
//        
//        board[i][j] = '*';
//        // if (i > 1 && board[i-1][j] == 'O')
//            boundaryDFS(board, i-1, j);
//        // if (i < board.length - 2 && board[i+1][j] == 'O')
//            boundaryDFS(board, i+1, j);
//        // if (j > 1 && board[i][j-1] == 'O')
//            boundaryDFS(board, i, j-1);
//        // if (j < board[i].length - 2 && board[i][j+1] == 'O' )
//            boundaryDFS(board, i, j+1);
//    }
    
    // Works
  //Use DFS algo to turn internal however boundary-connected 'O' to '*';
    private void boundaryDFS(char[][] board, int i, int j) {
        
        if (board[i][j] == 'O')
            board[i][j] = '*';
        if (i > 1 && board[i-1][j] == 'O')
            boundaryDFS(board, i-1, j);
        if (i < board.length - 2 && board[i+1][j] == 'O')
            boundaryDFS(board, i+1, j);
        if (j > 1 && board[i][j-1] == 'O')
            boundaryDFS(board, i, j-1);
        if (j < board[i].length - 2 && board[i][j+1] == 'O' )
            boundaryDFS(board, i, j+1);
    }
    
    // Works except for the stupid SO case
  //Use DFS algo to turn internal however boundary-connected 'O' to '*';
//  private void boundaryDFS(char[][] board, int i, int j) {
//      
//      if(i <0 || j <0 || i >= board.length || j >= board[0].length || board[i][j] != 'O')
//          return;
//      
//      board[i][j] = '*';
//      // if (i > 1 && board[i-1][j] == 'O')
//          boundaryDFS(board, i-1, j);
//      // if (i < board.length - 2 && board[i+1][j] == 'O')
//          boundaryDFS(board, i+1, j);
//      // if (j > 1 && board[i][j-1] == 'O')
//          boundaryDFS(board, i, j-1);
//      // if (j < board[i].length - 2 && board[i][j+1] == 'O' )
//          boundaryDFS(board, i, j+1);
//  }
    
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
    
    public void generateRandom(char[][] board)
    {
        for(int i = 0;i<board.length;i++)
        {
            for(int j = 0;j<board[0].length;j++)
            {
                int rand = (int)(Math.random()*100);
                board[i][j] = (rand%2 == 1)?'O':'X';
            }
        }
    }
}
