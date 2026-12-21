/*
 * SortingAndTempLinkedList.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package intervals.meetingroomsii_lc253.rev1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 *
 */
public class PracticeN2 {
    public static void main( String[] args ) {
        PracticeN2 obj = new PracticeN2();
        
//        Interval[] intervals = { new Interval( 0, 30 ), new Interval( 5, 10 ), new Interval( 15, 20 ) };
        Interval[] intervals = { new Interval( 2, 15 ), new Interval( 36, 45 ), new Interval( 9, 29 ), new Interval( 16, 23 ), new Interval( 4, 9 ) };
//        Interval[] intervals = { new Interval( 7, 10 ), new Interval( 2, 4 ) };
        
        System.out.println( obj.minMeetingRooms( intervals ) );
    }
    
    public int minMeetingRooms(Interval[] intervals) {
        
        if(intervals == null || intervals.length == 0)
            return 0;
        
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
        
        // Sorting based on ascending order of descending does not work, because
        // say we have (2,4), (5,9), (1,10) sorted in descending end times
        // So (2,4) is one room      , rooms==1
        // So (5,9) in the same room , rooms==1
        // For(1,10), since 10 (start)>9(end of previous), does not mean that we can have the meeting here
        // because this meeting should've started at time 1. So you cannot wait for (2,4) and (5,9) to finish
//        Arrays.sort(intervals, new Comparator<Interval>(){
//            @Override
//            public int compare(Interval a, Interval b)
//            {                
//                if(a.end < b.end)
//                    return -1;
//                else if(a.end > b.end)
//                    return 1;
//                return 0;
//            }
//        });
                       
        ArrayList<Interval> currentMeetings = new ArrayList<>();
        for(int i = 0;i<intervals.length;i++)
        {
            for(int j = 0;j<currentMeetings.size();j++)
            {
                if(intervals[i].start >= currentMeetings.get(j).end)
                {
                    currentMeetings.remove(j);
                    break;
                }                    
            }
            
            currentMeetings.add(intervals[i]);
        }        
        return currentMeetings.size();
    }
}
