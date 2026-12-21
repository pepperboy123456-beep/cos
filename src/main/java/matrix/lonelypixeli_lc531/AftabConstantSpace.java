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
package matrix.lonelypixeli_lc531;

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class AftabConstantSpace {
    public static void main(String[] args) {
        char[][] picture = {{'W', 'W', 'B'},
                {'W', 'B', 'W'},
                {'B', 'W', 'W'}};
        
        AftabConstantSpace obj = new AftabConstantSpace();
        
        System.out.println(obj.findLonelyPixel(picture));
    }
    
    public int findLonelyPixel(char[][] picture)
    {
        int count = 0;
        int colZeroBlackPixelCount = 0;
        
        ArrayList<Cell> blackPixels = new ArrayList<>();
        
        for(int i = 0;i<picture.length;i++)
        {
            for(int j = 0;j<picture[0].length;j++)
            {
                if(picture[i][j] == 'B')
                {
                    //adding pixel for evaluating later
                    blackPixels.add(new Cell(i, j));
                    
                    //row
                    if(picture[i][0] == 'L')
                        picture[i][0] = 'N';
                    else if( picture[i][0] == 'W' || picture[i][0] == 'B' )
                    {
                        picture[i][0] = 'L';
                    }
                    
                    //col
                    if(j == 0)
                        colZeroBlackPixelCount++;
                    else
                    {
                        if(picture[0][j] == 'L')
                            picture[0][j] = 'N';
                        else if( picture[0][j] == 'W' || picture[0][j] == 'B' )
                        {
                            picture[0][j] = 'L';
                        }
                    }
                }
            }
        }
        
        for(int i = 0;i<blackPixels.size();i++)
        {
            Cell cell = blackPixels.get(i);
            
            //first col
            if(cell.j == 0)
            {
                if(picture[cell.i][0] == 'L' && colZeroBlackPixelCount == 1)
                    count++;
            }
            //any other col
            else
            {
                if(picture[cell.i][0] == 'L' && picture[0][cell.j] == 'L')
                    count++;
            }
        }
        
        return count;
    }
}
