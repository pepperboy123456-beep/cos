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
package intervals.insertinterval_lc57.rev1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main( String[] args ) {
        Practice obj = new Practice();
        
        // [1,2],[3,5],[6,7],[8,10],[12,16], insert and merge [4,9] in as [1,2],[3,10],[12,16].
//        List<Interval> input = new ArrayList<>(Arrays.asList(new Interval(1, 2),
//                new Interval(3, 5),
//                new Interval(6, 7),
//                new Interval(8, 10),
//                new Interval(12, 16)
//
//        ));
//        System.out.println( obj.insert( input, new Interval(4,9) ) );

        // [[1,5]]
        // [0,0]
        List<Interval> input = new ArrayList<>(Arrays.asList(new Interval(1, 5)));
        System.out.println( obj.insert( input, new Interval(0,0) ) );
    }
    
    public List<Interval> insert(List<Interval> intervals, Interval newInterval) {
        List<Interval> output = new ArrayList<>();
        
        if(intervals == null || newInterval == null)
            return output;
        
        Collections.sort(intervals, new Comparator<Interval>(){
            @Override
            public int compare(Interval a, Interval b)
            {
                if(a.start < b.start)
                    return -1;
                else if(a.start > b.start)
                    return 1;
                return 0;
            }
        });
        
        int i = 0;
        while(i<intervals.size() && intervals.get(i).end < newInterval.start)
        {
            output.add(intervals.get(i));
            i++;
        }
    
        int start = (i==intervals.size())?newInterval.start:Math.min(intervals.get(i).start, newInterval.start);
        while(i < intervals.size() && intervals.get(i).start <= newInterval.end)
        {
            i++;
        }
        int end = (i==0)?newInterval.end:Math.max(intervals.get(i-1).end, newInterval.end);
        output.add(new Interval(start, end));
        
        while(i < intervals.size())
        {
            output.add(intervals.get(i));
            i++;
        }
    
        return output;
    }
}

