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
package slidingwindow.movingaveragefromdatastream_lc346.rev1;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class MovingAverageQueue {
    
    Queue<Integer> myQueue;
    double sum;
    int windowSize;
    
    public static void main(String[] args) {
        
    }
    
    /** Initialize your data structure here. */
    public MovingAverageQueue(int size) {
        this.sum = 0;
        this.myQueue = new LinkedList<>();
        this.windowSize = size;
    }
    
    public double next(int val) {
        if(myQueue.size() == windowSize)
        {
            sum -= myQueue.remove();
        }
        
        myQueue.add(val);
        sum += val;
        
        return sum/myQueue.size();
    }
}
