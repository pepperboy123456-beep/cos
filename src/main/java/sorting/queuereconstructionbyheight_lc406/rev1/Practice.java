/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.queuereconstructionbyheight_lc406.rev1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main( String[] args ) {
        
        /* input : [[7,0], [4,4], [7,1], [5,0], [6,1], [5,2]] */
        int[][] people = { {7,0}, {4,4}, {7,1}, {5,0}, {6,1}, {5,2} };
        
        Practice obj = new Practice();
        
        obj.print( obj.reconstructQueue( people ) );
        System.out.println( "done" );
    }
    
    public int[][] reconstructQueue(int[][] people) {
        
        if(people == null || people.length == 0)
            return new int[0][0];
        
        Arrays.sort(people, new Comparator<int[]>(){            
            // sort by 0th index in descending order, and 1st index in ascending order
            // This is because the higher heights will have lesser people behind them
            // so, there will always be 0, 1, 2 indices.
            // If you sorted by first index ascending order, your first Data would be (4,4), which
            // But a 4th index does not currently exist in tmp
            // After sorting : [[7, 0], [7, 1], [6, 1], [5, 0], [5, 2], [4, 4]]
            // Had you sorted the other way : [[4, 4], [5, 0], [5, 2], [6, 1], [7, 0], [7, 1]]
            public int compare(int[] a1, int[] a2)
            {
                if(a1[0] != a2[0])
                {
                    if(a1[0]>a2[0])
                        return -1;
                    else
                        return 1;
                }
                else
                {
                    if(a1[1] < a2[1])
                        return -1;
                    else
                        return 1;  
                }              
            }
        });
        
        List<Data> tmp = new ArrayList<>();
        for(int i = 0;i<people.length;i++)
        {
            tmp.add(people[i][1], new Data(people[i][0], people[i][1]));
        }
    
        int[][] output = new int[people.length][people[0].length];
        for(int i = 0;i<people.length;i++)
        {
            output[i] = new int[]{tmp.get(i).firstIndex, tmp.get(i).secondIndex};
        }
        
        return output;
    }
    
    /* print al */
    public void print( ArrayList<int[]> al )
    {
        for(int i = 0;i<al.size();i++)
        {
            print( al.get( i ) );
        }
        System.out.println( "" );
    }
    
    /* print 1d array */
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " " );
    }
    
    /* print 2d array */
    public void print(int[][] a)
    {
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                System.out.print( a[i][j] + " " );
            }
            System.out.print( "  " );
        }
    }
    
    class Data
    {
        int firstIndex;
        int secondIndex;
        
        public Data(int firstIndex, int secondIndex) {
            this.firstIndex = firstIndex;
            this.secondIndex = secondIndex;
        }
        
        @Override
        public String toString()
        {
            return "["+firstIndex+","+secondIndex+"]";
        }
    }
}
