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
package dynamicprogramming.longestlineofconsecutiveoneinmatrix_lc562.rev1;

/**
 * @author aftabhassan
 *
 */
public class AftabBrute {
    public static void main(String[] args) {
//        int[][] a = {{0,1,1,0},
//                     {0,1,1,0},
//                     {0,0,0,1}};
        int[][] a = {{1}};
        
        AftabBrute obj = new AftabBrute();
        System.out.println(obj.longestLine(a));
    }
    
    public int longestLine(int[][] a) {
        
        if(a==null || a.length == 0 || a[0].length==0)
            return 0;
        
        int max = 0;
        
        // checking every row
        int count = 0;
        for(int i = 0;i<a.length;i++)
        {
            count = 0;
            for(int j = 0;j<a[0].length;j++)
            {
                if(a[i][j]==1)
                    count++;
                else
                {
                    max = Math.max(max, count);
                    count = 0;
                }
            }
            max = Math.max(max, count);
        }
        
        // checking every column
        count = 0;
        for(int j = 0;j<a[0].length;j++)
        {
            count = 0;
            for(int i = 0;i<a.length;i++)
            {
                if(a[i][j]==1)
                    count++;
                else
                {
                    max = Math.max(max, count);
                    count = 0;
                }
            }
            max = Math.max(max, count);
        }
        
        // checking diagonal - going row down
        count = 0;
        for(int d = 0;d<a.length;d++)
        {
            int i = d;
            int j = 0;
            count = 0;
            while(i < a.length && j < a[0].length)
            {
                if(a[i][j] == 1)
                    count++;
                else
                {
                    max = Math.max(max, count);
                    count = 0;
                }
                i++;
                j++;
            }
            max = Math.max(max, count);
        }
        for(int d = 1;d<a[0].length;d++)//going column right
        {
            int i = 0;
            int j = d;
            count = 0;
            while(i < a.length && j < a[0].length)
            {
                if(a[i][j] == 1)
                    count++;
                else
                {
                    max = Math.max(max, count);
                    count = 0;
                }
                i++;
                j++;
            }
            max = Math.max(max, count);
        }
        
        // checking reverse diagonal - going row up
        count = 0;
        for(int d = a.length-1;d>=0;d--)
        {
            int i = d;
            int j = a[0].length-1;
            count = 0;
            while(i < a.length && j >=0 )
            {
                if(a[i][j] == 1)
                    count++;
                else
                {
                    max = Math.max(max, count);
                    count = 0;
                }
                i++;
                j--;
            }
            max = Math.max(max, count);
        }
        for(int d = a[0].length-1;d>=0;d--)
        {
            int i = 0;
            int j = d;
            count = 0;
            while(i < a.length && j >=0 )
            {
                if(a[i][j] == 1)
                    count++;
                else
                {
                    max = Math.max(max, count);
                    count = 0;
                }
                i++;
                j--;
            }
            max = Math.max(max, count);
        }
        
        return max;
    }
}
