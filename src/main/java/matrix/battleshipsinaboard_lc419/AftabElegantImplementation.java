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
package matrix.battleshipsinaboard_lc419;

/**
 * @author aftabhassan
 *
 */
public class AftabElegantImplementation {
    public static void main(String[] args) {
        char[][] board = {
                {'X','.','.','X'},
                {'.','.','.','X'},
                {'.','.','.','X'}};
        AftabElegantImplementation obj = new AftabElegantImplementation();
        
        System.out.println(obj.countBattleships(board));
    }
    
    public int countBattleships(char[][] board) {
        
        if(board == null || board.length == 0 || board[0].length == 0)
            return 0;
        
        int[] coordinates = {-1, 1, -1, 1};
        
        int count = 0;
        for(int i = 0;i<board.length;i++)
        {
            for(int j = 0;j<board[0].length;j++)
            {
                if(board[i][j] == 'X')
                {                    
                    count++;
                    board[i][j] = '.';
                    int originalI = i;
                    int originalJ = j;
                    
                    i--;
                    while(i>=0 && board[i][j] == 'X')
                    {
                        board[i][j] = '.';
                        i--;
                    }
                    
                    i = originalI;
                    j = originalJ;
                    i++;
                    while(i<board.length && board[i][j] == 'X')
                    {
                        board[i][j] = '.';
                        i++;
                    }
                    
                    i = originalI;
                    j = originalJ;
                    j--;
                    while(j>=0 && board[i][j] == 'X')
                    {
                        board[i][j] = '.';
                        j--;
                    }
                    
                    i = originalI;
                    j = originalJ;
                    j++;
                    while(j<board[0].length && board[i][j] == 'X')
                    {
                        board[i][j] = '.';
                        j++;
                    }
                }
            }
        }
        return count;
    }
}
