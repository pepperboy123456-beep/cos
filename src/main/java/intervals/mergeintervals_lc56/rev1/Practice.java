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
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    public static void main( String[] args ) {
        List<Interval> intervals = new ArrayList<>();
        
        intervals.add( new Interval(1,3) );
        intervals.add( new Interval(2,6) );
        intervals.add( new Interval(8, 10) );
        intervals.add( new Interval(15, 19) );
        intervals.add( new Interval(7, 18) );
        
//        intervals.add( new Interval(1,4) );
//        intervals.add( new Interval(0,4) );

        Practice obj = new Practice();
        System.out.println( obj.merge( intervals ));
    }
    
    public List<Interval> merge(List<Interval> intervals) {
        List<Interval> output = new ArrayList<>();
        
        if(intervals == null || intervals.size() == 0)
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
        
        Integer startOfMergedInterval = null; 
        Integer endOfMergedInterval = null;
        for(int i = 0;i<intervals.size();i++)
        {
            if( startOfMergedInterval == null && endOfMergedInterval == null)
            {
                startOfMergedInterval = intervals.get(i).start;
                endOfMergedInterval = intervals.get(i).end;
            }
            
            else if( intervals.get(i).start <= endOfMergedInterval)
            {
                endOfMergedInterval = Math.max(endOfMergedInterval, intervals.get(i).end);
            }
                
            else
            {
                output.add(new Interval(startOfMergedInterval, endOfMergedInterval));
                startOfMergedInterval = intervals.get(i).start;
                endOfMergedInterval = intervals.get(i).end;
            }
        }
        if(startOfMergedInterval!= null && endOfMergedInterval!= null)
            output.add(new Interval(startOfMergedInterval, endOfMergedInterval));
        
        return output;
    }
}
