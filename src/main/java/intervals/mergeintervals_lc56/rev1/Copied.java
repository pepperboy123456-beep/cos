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
package intervals.mergeintervals_lc56.rev1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    
    public static void main( String[] args ) {
        List<Interval> intervals = new ArrayList<>();
        
        intervals.add( new Interval(1,3) );
        intervals.add( new Interval(2,6) );
        intervals.add( new Interval(8, 10) );
        intervals.add( new Interval(15, 18) );
        intervals.add( new Interval(7, 18) );
        
        Copied obj = new Copied();
        System.out.println( obj.merge( intervals ));
    }
    
    public List<Interval> merge(List<Interval> intervals) {
        if (intervals.size() <= 1)
            return intervals;
        
        // Sort by ascending starting point using an anonymous Comparator
        intervals.sort((i1, i2) -> Integer.compare(i1.start, i2.start));
        
        List<Interval> result = new LinkedList<Interval>();
        int start = intervals.get(0).start;
        int end = intervals.get(0).end;
        
        for (Interval interval : intervals) {
            if (interval.start <= end) // Overlapping intervals, move the end if needed
                end = Math.max(end, interval.end);
            else {                     // Disjoint intervals, add the previous one and reset bounds
                result.add(new Interval(start, end));
                start = interval.start;
                end = interval.end;
            }
        }
        
        // Add the last interval
        result.add(new Interval(start, end));
        return result;
    }

}