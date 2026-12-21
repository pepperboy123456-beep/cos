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
package graphs.gocapture;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
//        int[][] a = {
//                {0, 0, 0},
//                {0, 1, 0},
//                {0, 0, 0},
//        };
//        int xCoordinate = 1;
//        int yCoordinate = 1;
        
//        int[][] a = {
//                {0, 0, 0},
//                {0, 1, 0},
//                {0, 1, 0},
//                {0, 0, 0},
//        };
//        int xCoordinate = 2;
//        int yCoordinate = 1;
        
//        int[][] a = {
//                {1, 1, 0},
//                {0, 1, 0},
//                {0, 0, 0},
//        };
//        int xCoordinate = 1;
//        int yCoordinate = 1;
        
        int[][] a = {
                {1, 1, 0},
                {1, 0, 1},
                {1, 1, 1},
        };
        int xCoordinate = 2;
        int yCoordinate = 1;
              
        boolean[][] visited = new boolean[a.length][a[0].length];
//        System.out.println(obj.validateCanZeroCaptureOne(a, xCoordinate, yCoordinate, visited));
        System.out.println(obj.validateCanOneCaptureZero(a, xCoordinate, yCoordinate, visited));
//        System.out.println(obj.validateCanGoBoardBeCaptured(a, xCoordinate, yCoordinate));
    }
    
    public boolean validateCanGoBoardBeCaptured(int[][] a, int i, int j)
    {
        //current
        boolean[][] visited = new boolean[a.length][a[0].length];
        boolean isCaptured = validateCanZeroCaptureOne(a, i, j-1, visited);
        
        if(isWithinBounds(a, i, j-1) && a[i][j-1] == 0)
        {
            visited = new boolean[a.length][a[0].length];
            isCaptured = validateCanOneCaptureZero(a, i, j, visited);
            if(isCaptured)
                return true;
        }        
        
        if(isWithinBounds(a, i, j+1) && a[i][j+1] == 0)
        {
            visited = new boolean[a.length][a[0].length];
            isCaptured = validateCanOneCaptureZero(a, i, j+1, visited);
            if(isCaptured)
                return true;
        }        
        
        if(isWithinBounds(a, i-1, j) && a[i-1][j] == 0)
        {
            visited = new boolean[a.length][a[0].length];
            isCaptured = validateCanOneCaptureZero(a, i-1, j, visited);
            if(isCaptured)
                return true;
        }        
        
        if(isWithinBounds(a, i+1, j) && a[i+1][j] == 0)
        {
            visited = new boolean[a.length][a[0].length];
            isCaptured = validateCanOneCaptureZero(a, i+1, j, visited);
            if(isCaptured)
                return true;
        }        
       
        return false;
    }
    
    // method to check if 0 can capture 1
    // true  : indicates board would be captured upon making the move
    // false : indicates board would not be captured upon making the move
    /*
     * Case 1 : true
     * 0 0 0
     * 0   0
     * 0 0 0
     * 
     * Case 2 : true
     * 0 0 0
     * 0 1 0
     * 0   0
     * 0 0 0
     * 
     * Case 3 : false
     * 1 1 0
     * 0 1 0
     * 0 0 0
     */
    public boolean validateCanZeroCaptureOne(int[][] a, int i, int j, boolean[][] visited)
    {
        if(!isWithinBounds(a, i, j))
            return false;
        
        if(visited[i][j])
            return true;        
        visited[i][j] = true;
        
        if(a[i][j] == 0)
            return true;
                       
        boolean left = validateCanZeroCaptureOne(a, i, j-1, visited);
        boolean right = validateCanZeroCaptureOne(a, i, j+1, visited);
        boolean up = validateCanZeroCaptureOne(a, i-1, j, visited);
        boolean down = validateCanZeroCaptureOne(a, i+1, j, visited);
        
        return left && right && up && down;
    }
    
    // method to check if 0 can capture 1
    // true  : indicates board would be captured upon making the move
    // false : indicates board would not be captured upon making the move
    /*
     * Case 4 : true
     * 1 1 1
     * 1 0 1
     * 1   1
     * 
     * Case 5 : true
     * 
     * 
     */
    public boolean validateCanOneCaptureZero(int[][] a, int i, int j, boolean[][] visited)
    {
        if(i < 0 || j < 0 || i == a.length || j == a[0].length)
            return false;
        
        if(visited[i][j])
            return true;
        visited[i][j] = true;
        
        if(a[i][j] == 1)
            return true;        
        
        boolean left = validateCanZeroCaptureOne(a, i, j-1, visited);
        boolean right = validateCanZeroCaptureOne(a, i, j+1, visited);
        boolean up = validateCanZeroCaptureOne(a, i-1, j, visited);
        boolean down = validateCanZeroCaptureOne(a, i+1, j, visited);
        
        return left && right && up && down;
    }
    
    boolean isWithinBounds(int[][] a, int i, int j)
    {
        if(i >= 0 && j >= 0 && i < a.length && j < a[0].length)
            return true;
        return false;
    }
}
