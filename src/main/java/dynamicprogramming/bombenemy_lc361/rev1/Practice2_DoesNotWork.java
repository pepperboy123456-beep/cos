/*
 * Dynamic.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.bombenemy_lc361.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice2_DoesNotWork {
    public static void main( String[] args ) {
//        char[][] grid = { {'E','E','0','0'}, 
//                          {'E','0','W','E'}, 
//                          {'0','W','0','E'} };
        
        char[][] grid = {   {'0','E','0','0'}, 
                            {'E','0','W','E'}, 
                            {'0','E','0','0'} };
        
//        char[][] grid = {   {'E','W','E'}, 
//                {'E','W','E'},  
//                {'0','W','E'} };
        
//        char[][] grid = {   {'E','E','0','E'}, 
//                            {'E','E','E','E'}, 
//                            {'E','E','E','E'} };
        
        /*
         * 0 E 0 0
           E 0 W E
           0 E 0 0
         */
//        char[][] grid = {    
//                            {'E','E','E'},
//                            {'E','E','E'},
//                            {'E','W','E'},
//                            {'E','0','E'},
//                        };
        
//        char[][] grid = { {'E','W','E','E','0','E','W','E'} 
//                 };
        
        Practice2_DoesNotWork obj = new Practice2_DoesNotWork();
        System.out.println( obj.maxKilledEnemies( grid ) );
    }
    
    /*
     * This does not work, because,
     * 0 E 0 0
     * E 0 W E
     * 0 E 0 0
     * 
     * Because, say you are at 1,1, you are still allowed to use the E at 2,1,
     * but this method thinks that you are only allowed to see the Es until then
     */
    int maxKilledEnemies(char[][] grid)
    {
        if(grid==null || grid.length == 0 || grid[0].length == 0)
            return 0;
        
        int m = grid.length;
        int n = grid[0].length;
        int result = 0, rowhits=0;
        int[] colhits = new int[n];
        for (int i=0; i<m; i++)
        {            
            for(int j = 0;j<n;j++)
            {
                if(j == 0 || grid[i][j-1] == 'W')
                    rowhits = 0;
                if(grid[i][j] == 'E')
                    rowhits++;
                
                if(i == 0 || grid[i-1][j] == 'W')
                    colhits[j] = 0;
                if(grid[i][j] == 'E')
                    colhits[j]++;
                
                if(grid[i][j] == '0')
                    result = Math.max(result, rowhits + colhits[j]);
            }
        }
        return result;
    }
}
