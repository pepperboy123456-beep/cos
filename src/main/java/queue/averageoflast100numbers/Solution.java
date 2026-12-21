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
package queue.averageoflast100numbers;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    Queue<Integer> queue;
    int runningSum = 0;
    int maxQueueSize = 5;
    Integer oldestLatency = null;
    
    /**
     * 
     */
    public Solution() {
        queue = new LinkedList<>();
    }
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        System.out.println(obj.getMean());
        
        obj.insert(1);
        obj.insert(2);
        System.out.println(obj.getMean());
        
        obj.insert(3);
        System.out.println(obj.getMean());
        obj.insert(4);
        System.out.println(obj.getMean());
        
        obj.insert(5);
        obj.insert(-5);
        System.out.println(obj.getMean());
        obj.insert(6);
        System.out.println(obj.getMean());
        
        obj.insert(7);
        obj.insert(7);
        obj.insert(7);
        obj.insert(7);
        obj.insert(7);
        obj.insert(7);
        System.out.println(obj.getMean());
    }
    
    public void insert(int latency)
    {
        if (latency < 0) {
            throw new IllegalArgumentException();
        }
        
        if(queue.size() >= maxQueueSize)
            runningSum -= queue.poll();
        
        queue.add(latency);
        runningSum += latency;
    }
    
    public Double getMean()
    {
        if(queue.size()==0)
            return null;
        
        return Double.valueOf((runningSum/queue.size()));
    }
}
