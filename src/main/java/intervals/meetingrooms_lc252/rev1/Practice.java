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
public class Practice {
            
    public static void main(String[] args) {
        Interval[] intervals = { new Interval(0, 30), new Interval(5, 10), new Interval(15, 20) };
        
        Practice obj = new Practice();
        
        System.out.println(obj.canAttendMeetings(intervals));
    }
    
    public boolean canAttendMeetings(Interval[] intervals) {
        
        Arrays.sort(intervals, new Comparator<Interval>(){
            @Override
            public int compare(Interval a, Interval b)
            {
                if(a.start < b.start)
                    return -1;
                else if(b.start < a.start)
                    return 1;
                return 0;               
            }
        });
       
        for(int i = 0;i<intervals.length-1;i++)
        {
            if(intervals[i].end > intervals[i+1].start)
                return false;
        }
        
        return true;
    }
}
