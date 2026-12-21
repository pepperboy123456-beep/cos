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
package intervals.meetingrooms_lc252.rev1;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 *
 */
/**
 * Definition for an interval.
 * public class Interval {
 *     int start;
 *     int end;
 *     Interval() { start = 0; end = 0; }
 *     Interval(int s, int e) { start = s; end = e; }
 * }
 */
public class Solution {
    public boolean canAttendMeetings(Interval[] intervals) {
        
        Arrays.sort( intervals, new IntervalComparator() );
        
        boolean canCannotAttend = true;
        
        for(int i = 1;i<intervals.length;i++)
        {
            if(intervals[i].start < intervals[i-1].end)
            {
                canCannotAttend = false;
                break;
            }
        }
        
        return canCannotAttend;
    }
}

class Interval 
{
    int start;
    int end;
    Interval() { start = 0; end = 0; }
    Interval(int s, int e) { start = s; end = e; }   
}

class IntervalComparator implements Comparator<Interval>
{
    
    public IntervalComparator() {
        
    }
    
    @Override
    public int compare(Interval i1, Interval i2)
    {
        return i1.start - i2.start;
    }
}