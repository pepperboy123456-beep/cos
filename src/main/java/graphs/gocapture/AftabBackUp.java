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
public class AftabBackUp {
    public static void main(String[] args) {
        AftabBackUp obj = new AftabBackUp();
        
        int[][] a = {
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0},
        };
        
//        int[][] a = {
//                {0, 0, 0},
//                {0, 1, 0},
//                {0, 1, 0},
//                {0, 0, 0},
//        };
        
//        int[][] a = {
//                {1, 1, 0},
//                {0, 1, 0},
//                {0, 0, 0},
//        };
                
        System.out.println(obj.validateCanGoBoardBeCaptured(a, 1, 1));
    }
    
    public boolean validateCanGoBoardBeCaptured(int[][] a, int i, int j)
    {
        //current
        boolean[][] visited = new boolean[a.length][a[0].length];
        boolean canZeroCaptureOneCurrent = validateCanZeroCaptureOne(a, i, j, visited);
        
        visited = new boolean[a.length][a[0].length];
        boolean canOneCaptureZeroCurrent = validateCanOneCaptureZero(a, i, j, visited, null);
        
        //left
        visited = new boolean[a.length][a[0].length];
        boolean canZeroCaptureOneLeft = validateCanZeroCaptureOne(a, i, j, visited);
        
        visited = new boolean[a.length][a[0].length];
        boolean canOneCaptureZeroLeft = validateCanOneCaptureZero(a, i, j, visited, null);
        
        //right
        visited = new boolean[a.length][a[0].length];
        boolean canZeroCaptureOneRight = validateCanZeroCaptureOne(a, i, j, visited);
        
        visited = new boolean[a.length][a[0].length];
        boolean canOneCaptureZeroRight = validateCanOneCaptureZero(a, i, j, visited, null);
        
        //down
        visited = new boolean[a.length][a[0].length];
        boolean canZeroCaptureOneCurrentDown = validateCanZeroCaptureOne(a, i, j, visited);
        
        visited = new boolean[a.length][a[0].length];
        boolean canOneCaptureZeroDown = validateCanOneCaptureZero(a, i, j, visited, null);
        
        return canZeroCaptureOneCurrent && canOneCaptureZeroCurrent &&
                canZeroCaptureOneLeft &&  canOneCaptureZeroLeft &&
                canZeroCaptureOneRight && canOneCaptureZeroRight &&
                canZeroCaptureOneCurrentDown && canOneCaptureZeroDown;
    }
    
    // method to check if 0 can capture 1
    // true  : indicates board would be captured upon making the move
    // false : indicates board would not be captured upon making the move
    /*
     * Case 1 : true
     * 0 0 0
     * 0 1 0
     * 0 0 0
     * 
     * Case 2 : true
     * 0 0 0
     * 0 1 0
     * 0 1 0
     * 0 0 0
     * 
     * Case 3 : false
     * 1 1 0
     * 0 1 0
     * 0 0 0
     */
    public boolean validateCanZeroCaptureOne(int[][] a, int i, int j, boolean[][] visited)
    {
        if(i < 0 || j < 0 || i == a.length || j == a[0].length)
            return false;
        
        if(a[i][j] == 0)
            return true;
        
        if(visited[i][j])
            return false;
        
        visited[i][j] = true;
//        a[i][j] = 0;
        boolean left = validateCanZeroCaptureOne(a, i, j-1, visited);
        boolean right = validateCanZeroCaptureOne(a, i, j+1, visited);
        boolean up = validateCanZeroCaptureOne(a, i-1, j, visited);
        boolean down = validateCanZeroCaptureOne(a, i+1, j, visited);
        
        return left && right && up && down;
    }
    
    public boolean validateCanOneCaptureZero(int[][] a, int i, int j, boolean[][] visited, Boolean[] result)
    {
        if(a[i][j] == 0)
        {
            if(result == null)
            {
                result = new Boolean[1];
                result[0] = validateCanOneCaptureZeroHelper(a, i, j, visited);
            }                
            return result[0];
        }
         
        else
        {
            boolean left = validateCanOneCaptureZero(a, i, j-1, visited, result);
            boolean right = validateCanOneCaptureZero(a, i, j+1, visited, result);
            boolean up = validateCanOneCaptureZero(a, i-1, j, visited, result);
            boolean down = validateCanOneCaptureZero(a, i+1, j, visited, result);
            return left && right && up && down;
        }
    }
       
    public boolean validateCanOneCaptureZeroHelper(int[][] a, int i, int j, boolean[][] visited)
    {
        if(i < 0 || j < 0 || i == a.length || j == a[0].length)
            return false;
        
        if(a[i][j] == 1)
            return true;
        
        if(visited[i][j])
            return false;
        
        visited[i][j] = true;
//        a[i][j] = 1;
        boolean left = validateCanZeroCaptureOne(a, i, j-1, visited);
        boolean right = validateCanZeroCaptureOne(a, i, j+1, visited);
        boolean up = validateCanZeroCaptureOne(a, i-1, j, visited);
        boolean down = validateCanZeroCaptureOne(a, i+1, j, visited);
        
        return left && right && up && down;
    }
}
