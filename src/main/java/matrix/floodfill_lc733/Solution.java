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
package matrix.floodfill_lc733;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        int[][] image = { {0, 0}, {0, 0} };
        
        Solution obj = new Solution();
        int i = 0;
        int j = 0;
        int newColor = 2;
        int[][] output = obj.floodFill(image, i, j, newColor);
        
        obj.print(output);
    }
    
    public int[][] floodFill(int[][] image, int i, int j, int newColor)
    {
        if(image == null || image.length == 0 || image[0].length == 0)
            return image;
        
        int originalColor = image[i][j];
        
        if(originalColor == newColor)
            return image;
        floodFillHelper(image, i, j, originalColor, newColor);
        
        return image;
    }
    
    public int[][] floodFillHelper(int[][] image, int i, int j, int originalColor, int newColor)
    {
        if(!isValid(image, i, j, originalColor, newColor))
            return image;
        
        image[i][j] = newColor;
        floodFillHelper(image, i, j+1, originalColor, newColor);
        floodFillHelper(image, i, j-1, originalColor, newColor);
        floodFillHelper(image, i+1, j, originalColor, newColor);
        floodFillHelper(image, i-1, j, originalColor, newColor);
        return image;
    }
    
    public boolean isValid(int[][] image, int i, int j, int originalColor, int newColor)
    {
        if(i < 0 || j < 0 || i == image.length || j == image[0].length || image[i][j] != originalColor)
            return false;
        return true;
    }
    
    public void print(int[][] a)
    {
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
