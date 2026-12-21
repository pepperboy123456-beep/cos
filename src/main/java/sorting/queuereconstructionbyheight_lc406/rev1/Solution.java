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

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main( String[] args ) {
        
        /* input : [[7,0], [4,4], [7,1], [5,0], [6,1], [5,2]] */
        int[][] people = { {7,0}, {4,4}, {7,1}, {5,0}, {6,1}, {5,2} };
        
        Solution obj = new Solution();
        
        obj.print( obj.reconstructQueue( people ) );
        System.out.println( "done" );
    }
    
    public int[][] reconstructQueue(int[][] people) {
       if(people == null || people.length == 0)
           return new int[0][0];
        
       int[][] output = new int[people.length][people[0].length];
       
       /* sort by 0th index in descending order, and 1st index in ascending order if 0th index is same */
       Arrays.sort( people, new Comparator<int[]>(){
           @Override
           public int compare( int[] a1, int[] a2)
           {
               /* if {6,x} and {7,y} , then {7,y} and {6,x} */
               if(a1[0] != a2[0])
               {
                   if(a1[0] > a2[0])
                       return -1;
                   return 1;
               }
               /* if {6,100} and {6,20} , then {6,20} and {6,100} */
               else{
                   if( a1[1] > a2[1])
                       return 1;
                   return -1;
               }
                   
           }
       });
       /* output of this step : [[7,0], [7,1], [6,1], [5,0], [5,2], [4,4]] */
       
       /* adding to an array list for inserting at correct index, without having to copy, and recover etc */
       /* This is needed, because the order is something that depends on the input, the same person, could be
        * standing in front, or all the way back, so this needs to be accommodated */
       ArrayList<int[]> tmp = new ArrayList<>();
       for(int i = 0;i<people.length;i++)
       {
           tmp.add( people[i][1], new int[]{people[i][0], people[i][1]} );
       }
       /* output of this step : [[5,0], [7,0], [5,2], [6,1], [4,4], [7,1] ] */
       
       /* converting back to 2d array form because, that's the return type expected */
       for(int i = 0;i<tmp.size();i++)
       {
           output[i] = tmp.get( i );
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
        System.out.print("(");
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + "," );
        System.out.print(")");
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
}
