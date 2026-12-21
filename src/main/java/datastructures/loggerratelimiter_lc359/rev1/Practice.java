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
package datastructures.loggerratelimiter_lc359.rev1;

import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */

public class Practice {

    PriorityQueue<LogP> minHeap;
    HashSet<String> currentLogs;
    
    public static void main(String[] args) {
        Practice logger = new Practice();
        
        // logging string "foo" at timestamp 1
        System.out.println(logger.shouldPrintMessage(1, "foo")); 
    
        // logging string "bar" at timestamp 2
        System.out.println(logger.shouldPrintMessage(2,"bar"));
    
        // logging string "foo" at timestamp 3
        System.out.println(logger.shouldPrintMessage(3,"foo"));
    
        // logging string "bar" at timestamp 8
        System.out.println(logger.shouldPrintMessage(8,"bar"));
    
        // logging string "foo" at timestamp 10
        System.out.println(logger.shouldPrintMessage(10,"foo"));
    
        // logging string "foo" at timestamp 11
        System.out.println(logger.shouldPrintMessage(11,"foo"));
    }
    
    /** Initialize your data structure here. */
    public Practice() {
        currentLogs = new HashSet<>();
        minHeap = new PriorityQueue<LogP>(10, new Comparator<LogP>(){
            @Override
            public int compare(LogP l1, LogP l2)
            {
                return l1.timestamp - l2.timestamp;
            }
        });
    }
    
    /** Returns true if the message should be printed in the given timestamp, otherwise returns false.
        If this method returns false, the message will not be printed.
        The timestamp is in seconds granularity. */
    public boolean shouldPrintMessage(int timestamp, String message) {
        while(minHeap.size() > 0 && minHeap.peek().timestamp <= timestamp-10)
        {
            currentLogs.remove(minHeap.peek().message);
            minHeap.poll();
        }
        
        if(currentLogs.contains(message))
            return false;
        else
        {
            minHeap.add(new LogP(timestamp, message));
            currentLogs.add(message);
            return true;
        }
    }
}

class LogP
{
    int timestamp;
    String message;
    
    public LogP( int timestamp, String message ) {
        this.timestamp = timestamp;
        this.message = message;
    }
}

/**
 * Your Logger object will be instantiated and called as such:
 * Logger obj = new Logger();
 * boolean param_1 = obj.shouldPrintMessage(timestamp,message);
 */