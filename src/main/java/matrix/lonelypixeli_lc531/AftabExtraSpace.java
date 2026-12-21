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
public class AftabExtraSpace {
    public static void main(String[] args) {
        char[][] picture = {{'W', 'W', 'B'},
                {'W', 'B', 'W'},
                {'B', 'W', 'W'}};
        
        AftabExtraSpace obj = new AftabExtraSpace();
        
        System.out.println(obj.findLonelyPixel(picture));
    }
    
    public int findLonelyPixel(char[][] picture)
    {
        int count = 0;
        
        int[] r = new int[picture.length];
        int[] c = new int[picture[0].length];
        ArrayList<Cell> blackPixels = new ArrayList<>();
        
        for(int i = 0;i<picture.length;i++)
        {
            for(int j = 0;j<picture[0].length;j++)
            {
                if(picture[i][j] == 'B')
                {
                    r[i]++;
                    c[j]++;
                    blackPixels.add(new Cell(i, j));
                }
            }
        }
        
        for(int i = 0;i<blackPixels.size();i++)
        {
            if(r[blackPixels.get(i).i] == 1 && c[blackPixels.get(i).j] == 1)
                count++;
        }
        
        return count;
    }
}

class Cell
{
    int i;
    int j;
    
    public Cell( int i, int j ) {
        this.i = i;
        this.j = j;
    }
    
    public String toString()
    {
        return "["+i+","+j+"]";
    }
}
