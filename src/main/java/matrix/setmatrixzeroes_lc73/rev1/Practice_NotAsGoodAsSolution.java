/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package matrix.setmatrixzeroes_lc73.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice_NotAsGoodAsSolution {
    public static void main(String[] args) {
//        int[][] a = { {0,1,1,1}, {1,1,1,1} , {1,1,1,1} };
//        int[][] a = { {1,0,1,1}, {1,1,0,1}, {1,0,1,1}, {1,1,1,1} };
        int[][] a = { {1,1,1}, {0,1,2} };
        
        Practice_NotAsGoodAsSolution obj = new Practice_NotAsGoodAsSolution();
        
        obj.setZeroes(a);
        
        obj.print(a);
    }
    
    public void setZeroes(int[][] a) {
        
        boolean colZeroHasZero = false;
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                if(a[i][j] == 0)
                {
                    if(j == 0)
                        colZeroHasZero = true;
                    else
                        a[0][j] = 0;
                    
                    a[i][0] = 0;
                }
            }           
        }
        
        for(int i = 1;i<a.length;i++)
        {
            if(a[i][0] == 0)
            {
                for(int j = 1;j<a[0].length;j++)
                    a[i][j] = 0;
            }
        }
        
        for(int j = 1;j<a[0].length;j++)
        {
            if(a[0][j] == 0)
            {
                for(int i = 1;i<a.length;i++)
                    a[i][j] = 0;
            }
        }
        
        if(a[0][0] == 0)
        {
            for(int j = 1;j<a[0].length;j++)
                a[0][j] = 0;
        }
        if(colZeroHasZero == true)
        {
            for(int i = 0;i<a.length;i++)
                a[i][0] = 0;
        }
    }
    
    public void print(int[][] a){
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
