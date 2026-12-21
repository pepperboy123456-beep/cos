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
package matrix.numberofislands_lc200.rev1;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        
    }
    
public int numIslands(char[][] a) {
        
        int count = 0;
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                if(a[i][j] == '1')
                {
                    count++;
                    
                    numIslands(a, i, j);
                }
            }
        }
        
        return count;
    }
    
    public void numIslands(char[][] a, int i, int j) {
        
        if(i < 0 || j < 0 || i == a.length || j == a[0].length)
            return;
        
        if(a[i][j] == '1')
        {
            a[i][j] = '0';
            numIslands(a, i+1, j);
            numIslands(a, i, j+1);
            numIslands(a, i, j-1);
            numIslands(a, i-1, j);
        }
    }
}
