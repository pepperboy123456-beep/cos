/*
 * PostSO.java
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

/**
 * @author aftabhassan
 * http://stackoverflow.com/questions/42334861/is-it-possible-to-override-an-integer-array-in-java
 *
 */
public class PostSO {
    public static void main( String[] args ) {
        int[][] people = { {7,0}, {7,1}, {6,1}, {5,0}, {5,2}, {4,4} };
        
        PostSO obj = new PostSO();
        obj.test( people );
    }
    
    public void test( int[][] people)
    {
        int n = people.length;
        ArrayList<int[]> tmp = new ArrayList<>();
        for (int i = 0; i < n; i++)
        {
            tmp.add(people[i][1], new int[]{people[i][0], people[i][1]});
            
            print( tmp );//This works
            System.out.println( tmp );//But I want this to work
            System.out.println( "" );
        }
            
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
}
