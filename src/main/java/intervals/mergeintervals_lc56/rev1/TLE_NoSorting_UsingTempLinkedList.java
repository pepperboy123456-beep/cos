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
package intervals.mergeintervals_lc56.rev1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class TLE_NoSorting_UsingTempLinkedList {
    public static void main( String[] args ) {
        List<Interval> intervals = new ArrayList<>();
        
        //[[1,3],[0,2],[2,3],[4,6],[4,5],[5,5],[0,2],[3,3]]
//        intervals.add( new Interval(1,3) );
//        intervals.add( new Interval(0,2) );
//        intervals.add( new Interval(2,3) );
//        intervals.add( new Interval(4,6) );
//        intervals.add( new Interval(4,5) );
//        intervals.add( new Interval(5,5) );
//        intervals.add( new Interval(0,2) );
//        intervals.add( new Interval(3,3) );
        
        intervals.add( new Interval(1,3) );
        intervals.add( new Interval(4,6) );
        intervals.add( new Interval(1,4) );
        
        TLE_NoSorting_UsingTempLinkedList obj = new TLE_NoSorting_UsingTempLinkedList();
        System.out.println( obj.merge( intervals ));
    }
    
    /*
     * Given [1,3],[2,6],[8,10],[15,18],
            return [1,6],[8,10],[15,18].
     */
    public List<Interval> merge(List<Interval> intervals) {
        List<Interval> output = new LinkedList<Interval>();
        
        for(int i = 0;i<intervals.size();i++)
        {
            Interval current = intervals.get( i );
            
            if(i == 0)
            {
                output.add( current );
                continue;
            }
                
            Interval toAdd = current;
            for(int j = output.size()-1;j>=0;j--)
            {
                if( toAdd.start <= output.get( j ).start && toAdd.end >= output.get( j ).end )
                {
                    output.remove( j );
                }
                
                else if( (toAdd.start <= output.get( j ).start && toAdd.end >=  output.get( j ).start)
                        || (toAdd.start <= output.get( j ).end && toAdd.end >= output.get( j ).end)
                        )
                {
                    toAdd = new Interval( Math.min( toAdd.start, output.get( j ).start ), Math.max( toAdd.end, output.get( j ).end ));
                    output.remove( j );
                }
                
                else if( toAdd.start >= output.get( j ).start && toAdd.end <= output.get( j ).end )
                {
                    toAdd = null;
                    break;
                }
                    
            }
            
            if(toAdd != null)
                output.add( toAdd );
        }
        
        return output;
    }
}