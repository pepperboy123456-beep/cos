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
package intervals.nonoverlappingintervals_lc435.rev0;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 *
 */
public class SolutionSortByEndPoint {
    public static void main(String[] args) {
//        Interval[] intervals = { new Interval(49,61),new Interval(58,69),new Interval(61,73) };
//        Interval[] intervals = { new Interval(2,100),new Interval(1,90),
//                new Interval(0,80) };
//        Interval[] intervals = { new Interval(1,2),new Interval(2,3),
//                new Interval(3,4), new Interval(1,3) };
        Interval[] intervals = { new Interval(1,100),new Interval(2,3),
                new Interval(3,4), new Interval(4,5) };
        
        SolutionSortByEndPoint obj = new SolutionSortByEndPoint();
        
        System.out.println(obj.eraseOverlapIntervals(intervals));
    }
    
    class myComparator implements Comparator<Interval> {
        public int compare(Interval a, Interval b) {
            return a.end - b.end;
        }
    }
    public int eraseOverlapIntervals(Interval[] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        
        Arrays.sort(intervals, new myComparator());
        int count = 0;
        
        int end = intervals[0].end;
        for(int i = 1;i<intervals.length;i++)
        {
            //overlap - remove intervals[i] and proceed with the previous one, so end remains the same
            if( intervals[i].start < end  )
                count++;
            
            //got a new non-ovelapping interval, so this gets added, and the end of this becomes the new end
            else
                end = intervals[i].end;
        }
        
        return count;
    }
}
