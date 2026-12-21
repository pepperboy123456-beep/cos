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

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class CopiedSortingBothStartAndEndSeparately {
    public static void main( String[] args ) {
        CopiedSortingBothStartAndEndSeparately obj = new CopiedSortingBothStartAndEndSeparately();
        
//        Interval[] intervals = { new Interval( 1, 3 ), new Interval( 2, 100 ), new Interval( 4, 10 ) };
        Interval[] intervals = { new Interval( 2, 4 ), new Interval( 5, 9 ), new Interval( 1, 10 ) };
        System.out.println( obj.minMeetingRooms( intervals ) );
    }
    
    public int minMeetingRooms(Interval[] intervals) {
        int[] starts = new int[intervals.length];
        int[] ends = new int[intervals.length];
        for(int i=0; i<intervals.length; i++) {
            starts[i] = intervals[i].start;
            ends[i] = intervals[i].end;
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int rooms = 0;
        int endsItr = 0;
        for(int i=0; i<starts.length; i++) {
            if(starts[i]<ends[endsItr])
                rooms++;
            else
                endsItr++;
        }
        return rooms;
    }
}