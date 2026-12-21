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
public class Aftab {
    public static void main( String[] args ) {
        char[][] grid = { {'0','E','0','0'}, 
                          {'E','0','W','E'}, 
                          {'0','E','0','0'} };
        
        Aftab obj = new Aftab();
        System.out.println( obj.maxKilledEnemies( grid ) );
    }
    
    int maxKilledEnemies(char[][] a) {
        
        int maxCount = 0;
        int count = 0;
        for(int i = 0;i<a.length;i++, count = 0)
        {
            for(int j = 0;j<a[0].length;j++, count = 0)
            {
                if(a[i][j] == '0')
                {
                    //left
                    for(int k = j;k>=0;k--)
                    {
                        if(a[i][k] == 'E')
                            count++;
                        if(a[i][k] == 'W')
                            break;
                    }
                    
                    //right
                    for(int k = j+1;k<a[0].length;k++)
                    {
                        if(a[i][k] == 'E')
                            count++;
                        if(a[i][k] == 'W')
                            break;
                    }
                    
                    //up
                    for(int k = i;k>=0;k--)
                    {
                        if(a[k][j] == 'E')
                            count++;
                        if(a[k][j] == 'W')
                            break;
                    }
                    
                    //down
                    for(int k = i+1;k<a.length;k++)
                    {
                        if(a[k][j] == 'E')
                            count++;
                        if(a[k][j] == 'W')
                            break;
                    }
                    System.out.println("i=="+i+",j=="+j+",count=="+count);
                    maxCount = Math.max(count, maxCount);
                }
            }
        }
        
        return maxCount;
    }
}
