/*
 * CoverEightInLoop.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package matrix.shortestdistancefromallbuildings_lc317;

/**
 * @author aftabhassan
 *
 */
public class CoverEightInLoop {
    public static void main(String[] args) {
        CoverEightInLoop obj = new CoverEightInLoop();
        
        obj.coverFour();
        obj.coverFive();
        obj.coverSix();
        obj.coverEight();
    }
    
    public void coverFour()
    {
        int[] coordinates = {-1, 0, 1, 0, -1};
        print(coordinates);
    }
    
    // 4 + diagonal
    public void coverFive()
    {
        int[] coordinates = {-1, 0, 1, 1, 0, -1};
        print(coordinates);
    }
    
    // 4 + diagonal + reverse diagonal
    public void coverSix()
    {
        int[] coordinates = {1, -1, 0, 1, 1, 0, -1};
        print(coordinates);
    }
    
    public void coverEight()
    {
        int[] coordinates = {-1, 0, 1, 0, -1, -1, 1, 1, -1};
        print(coordinates);
    }
    
    public void print(int[] coordinates)
    {
        for(int i = 0;i<coordinates.length-1;i++)
        {
            System.out.println("("+coordinates[i]+","+coordinates[i+1]+")");
        }
        System.out.println("");
    }
}
