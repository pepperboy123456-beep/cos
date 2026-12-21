/*
 * Interval.java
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

/**
 * @author aftabhassan
 *
 */
public class Interval {
    
    int start;
    int end;
    Interval() { start = 0; end = 0; }
    Interval(int s, int e) { start = s; end = e; }
    
    @Override
    public String toString()
    {
         return "("+start+","+end+")";
    }
 }
