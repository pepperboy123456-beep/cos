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
public class NoBoardGiven_CTCI {
    
    int numberOfPossibleCombinations = 0;
    
    public static void main(String[] args) {
        int n = 8;
        
        NoBoardGiven_CTCI obj = new NoBoardGiven_CTCI();
        
        int[] rows = new int[n];
        obj.solveNQueens(0, rows, n);
        
        System.out.println("count == " + obj.numberOfPossibleCombinations);
    }
    
    public void solveNQueens(int row, int[] rows, int n)
    {
        if(row == n)
        {
            print(rows, n);
            numberOfPossibleCombinations++;
            return;
        }
        
        for(int col = 0;col<n;col++)
        {
            rows[row] = col;
            
            if(isValid(rows, row, col))
                solveNQueens(row+1, rows, n);
        }
    }
    
    public boolean isValid(int[] rows, int row, int col)
    {   
        // checking each row to see in which column it's queen lies, and returning false, if it's on the 
        // same as col  
        for(int  i = 0;i<row;i++)
        {
            int colHavingQueen = rows[i];
            if(colHavingQueen == col)
                return false;
        }
        
        for(int i = 0;i<row;i++)
        {
            int colHavingQueen = rows[i];
            if(Math.abs(i-row) == Math.abs(colHavingQueen-col))
                return false;
        }
        
        return true;
    }
    
    public void print(int[] rows, int n)
    {
        for(int i = 0;i<n;i++)
        {
            int colHavingQueen = rows[i];
            for(int j = 0;j<n;j++)
            {
                if(j == colHavingQueen)
                    System.out.print("1 ");
                else
                    System.out.print("0 ");
            }
            System.out.println("");
        }
        System.out.println("");
    }
}
