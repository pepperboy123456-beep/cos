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
package matrix.gameoflife_lc289.rev0;

/**
 * @author aftabhassan
 *
 */
public class InPlace {
    public static void main(String[] args) {
        InPlace obj = new InPlace();
        
//        int[][] a = {{1},{0},{0},{1},{0},{0},{1},{0},{0},{1}};
//        int[][] a = {{1,1}};
//        int[][] a = {{1,1},{1,0}};
        int[][] a = {{0,0,0,0,0,0},{0,0,1,1,0,0},{0,1,0,0,1,0},{0,0,1,1,0,0},{0,0,0,0,0,0}};
        
        obj.gameOfLife(a);
        
        obj.print(a);
    }
    
    public void gameOfLife(int[][] a) {
        
        int[][] output = new int[a.length][a[0].length];
        if(a.length > 0 && a[0].length > 0)
        {
            for(int i = 0;i<a.length;i++)
            {
                for(int j = 0;j<a[0].length;j++)
                {
                    System.out.println("i == " + i +",j == " + j);
                    System.out.println("a[2][2] == " + a[2][2]);
                    gameOfLife(a, i, j, output);
                }
            }
//            print(a);
            
            for(int i = 0;i<a.length;i++)
            {
                for(int j = 0;j<a[0].length;j++)
                {
                    a[i][j] >>= 1;
                }
            }
        }
            
    }
    
    /*
     * Any live cell with fewer than two live neighbors dies, as if caused by under-population.
        Any live cell with two or three live neighbors lives on to the next generation.
        Any live cell with more than three live neighbors dies, as if by over-population..
        Any dead cell with exactly three live neighbors becomes a live cell, as if by reproduction.
     */
    public void gameOfLife(int[][] a, int i, int j, int[][] output) {
        
        int live = 0;
        for(int ii = i-1;ii<=i+1;ii++)
        {
            if(ii < 0 || ii >= a.length)
                continue;
            
            for(int jj = j-1;jj<=j+1;jj++)
            {
                if(jj < 0 || jj >= a[0].length || (ii==i && jj==j))
                    continue;
                
                if( (a[ii][jj] & 1) == 1)
                {
                    System.out.println("live at "+ii+","+jj);
                    live++;
                }
                    
            }
        }
        System.out.println("live == " + live);
        System.out.println("");
        if( (live < 2) && (a[i][j] & 1) == 1 )
        {
            a[i][j] = 1;//01
        }
        
        if( (live == 2) && (a[i][j] & 1) == 1 )
        {
            a[i][j] = 3;//11
        }
        
        if(live == 3)
        {
            if( (a[i][j] & 1) == 1 )
            {
                a[i][j] = 3;//11
            }
            else
            {
                a[i][j] = 2;//10
            }
        }
        if( (live > 3) && ((a[i][j] & 1) == 1) )
        {
            a[i][j] = 1;//01
        }
    }
    
    public void print(int[][] a)
    {
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
                System.out.print(a[i][j] + " ");
            System.out.println("");
        }
    }
}
