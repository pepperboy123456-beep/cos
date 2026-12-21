/*
 * Brute.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.jumpgame_lc55.rev2;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class GraphSolution_TLE {
    public static void main( String[] args ) {
        GraphSolution_TLE obj = new GraphSolution_TLE();
        
        int[] a = {2, 0, 0};
        System.out.println( obj.canJump( a ) );
    }
    
//    [2,3,1,1,4]
    public boolean canJump(int[] a)
    {
        if(a.length == 0)
            return false;
        
        Queue<Integer> toDo = new LinkedList<>();
        HashSet<Integer> visited = new HashSet<>();
        toDo.add( 0 );
        visited.add( 0 );
        
        while(toDo.size() > 0)
        {
            int current = toDo.poll();
            
            if(current == a.length-1)
                return true;
            
            for(int j = 1;j<=a[current];j++)
            {
                int possible = j+current;
                if(!visited.contains( possible )){
                    visited.add (possible);
                    toDo.add( possible );
                }
            }
        }
        
        return false;
    }
}
