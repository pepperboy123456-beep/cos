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

public class Logger {

    PriorityQueue<Log> minHeap;
    HashSet<String> currentLogs;
    
    public static void main(String[] args) {
        Logger logger = new Logger();
        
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
    public Logger() {
        currentLogs = new HashSet<>();
        minHeap = new PriorityQueue<Log>(10, new Comparator<Log>(){
            @Override
            public int compare(Log l1, Log l2)
            {
                return l1.timestamp - l2.timestamp;
            }
        });
    }
    
    /** Returns true if the message should be printed in the given timestamp, otherwise returns false.
        If this method returns false, the message will not be printed.
        The timestamp is in seconds granularity. */
    public boolean shouldPrintMessage(int timestamp, String message) {
        
      //remove expired logs
        while(minHeap.size() > 0 && (timestamp-minHeap.peek().timestamp  >= 10))
        {
            Log root = minHeap.poll();
            currentLogs.remove(root.message);
        }
        
        if(currentLogs.contains(message))
        {
            return false;
        }
        else
        {
            Log newLog = new Log(timestamp, message);
            minHeap.add( newLog );
            currentLogs.add( newLog.message );
            return true;
        }
   
    }
}

class Log
{
    int timestamp;
    String message;
    
    public Log( int timestamp, String message ) {
        this.timestamp = timestamp;
        this.message = message;
    }
}

/**
 * Your Logger object will be instantiated and called as such:
 * Logger obj = new Logger();
 * boolean param_1 = obj.shouldPrintMessage(timestamp,message);
 */