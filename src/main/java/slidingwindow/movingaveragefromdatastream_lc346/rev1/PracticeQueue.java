/*
 * MovingAverage.java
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
 *In a stream, the idea is that you cannot store all the elements thus far
 *Clarify : Am I allowed to store all the elements so far
 */
public class PracticeQueue {
           
    Queue<Integer> store;
    double runningSum;
    int size;
    
    public static void main( String[] args ) {
        PracticeQueue obj = new PracticeQueue( 3 );
        System.out.println( obj.next( 1 ) );
        System.out.println( obj.next( 10 ) );
        System.out.println( obj.next( 3 ) );
        System.out.println( obj.next( 5 ) );
    }

    /** Initialize your data structure here. */
    public PracticeQueue(int size) {
        this.store = new LinkedList<>();
        this.runningSum = 0;
        this.size = size;
    }
    
    public double next(int val) {
        if(store.size() >= size)
            runningSum -= store.poll();
        store.add(val);
        runningSum += val;
                
        return runningSum/store.size();
    }
}

/**
 * Your MovingAverage object will be instantiated and called as such:
 * MovingAverage obj = new MovingAverage(size);
 * double param_1 = obj.next(val);
 */