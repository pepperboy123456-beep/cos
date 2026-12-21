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
public class UsingSorting {
    
    public static void main( String[] args ) {
        List<Interval> intervals = new ArrayList<>();
        
        intervals.add( new Interval(1,3) );
        intervals.add( new Interval(2,6) );
        intervals.add( new Interval(8, 10) );
        intervals.add( new Interval(15, 18) );
        intervals.add( new Interval(7, 18) );
        
        UsingSorting obj = new UsingSorting();
        System.out.println( obj.merge( intervals ));
    }
    
    public List<Interval> merge(List<Interval> intervals) {
        List<Interval> output = new ArrayList<>();
        
        if(intervals == null || intervals.size() == 0)
            return output;
        
        Collections.sort(intervals, new Comparator<Interval>(){
            public int compare(Interval i1, Interval i2)
            {
                return i1.start - i2.start;
            }
        });
        
        output.add(intervals.get(0));
        for(int i=1;i<intervals.size();i++)
        {
            Interval last = output.get(output.size()-1);
            
            if(intervals.get(i).start <= last.end)
            {
                output.remove(output.size()-1);
                output.add(new Interval(last.start, Math.max(last.end, intervals.get(i).end)));
            }
            else
                output.add(intervals.get(i));     
        }
        
        return output;
    }

}