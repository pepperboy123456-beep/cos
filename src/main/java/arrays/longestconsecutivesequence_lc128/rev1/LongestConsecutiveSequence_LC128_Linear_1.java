/*
 * LongestConsecutiveSequence_LC128_Linear.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.longestconsecutivesequence_lc128.rev1;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class LongestConsecutiveSequence_LC128_Linear_1 {
    public static void main( String[] args ) {
        LongestConsecutiveSequence_LC128_Linear_1 obj = new LongestConsecutiveSequence_LC128_Linear_1();
        
        int[] a = {6, 100, 4, 200, 1, 3, 2, 5, 7};
        System.out.println( obj.longestConsecutive( a ) );
    }
    
    public int longestConsecutive(int[] a) {
        
        Set<Integer> mySet = new HashSet<>();
        for(int i = 0;i<a.length;i++)
        {
            mySet.add(a[i]);
        }
        
        Queue<Integer> toDo = new LinkedList<>();
        Set<Integer> visited = new HashSet<Integer>();
        int total = 0;
        int count = 0;
        for(int i = 0;i<a.length;i++, toDo.clear(), count = 0)
        {
            if(!visited.contains( a[i] ))
            {
                toDo.add(a[i]);
                visited.add(a[i]);
                
                while(toDo.size() > 0)
                {
                    int current = toDo.poll();
                    count++;
                    if(mySet.contains(current+1) && !visited.contains(current+1))
                    {
                        toDo.add(current+1);
                        visited.add( current+1 );
                    }
                        
                    if(mySet.contains(current-1) && !visited.contains(current-1))
                    {
                        toDo.add(current-1);
                        visited.add( current-1 );
                    }
                        
                }
                
                total = Math.max(total, count);
            }
            
        }
        
        
        return total;
    }
}
