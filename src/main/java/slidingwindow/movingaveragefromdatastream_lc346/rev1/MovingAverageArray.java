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

/**
 * @author aftabhassan
 *
 *In a stream, the idea is that you cannot store all the elements thus far
 *Clarify : Am I allowed to store all the elements so far
 */
public class MovingAverageArray {
    
    int[] window;
    int i = 0;/* Anything that is not defined to be, in configurable mode per object, should be initialized here */
    double sum = 0;/* Or that is a constant for all objects can be defined here */
    int size;
    
    public static void main( String[] args ) {
        MovingAverageArray obj = new MovingAverageArray( 3 );
        System.out.println( obj.next( 1 ) );
        System.out.println( obj.next( 10 ) );
        System.out.println( obj.next( 3 ) );
        System.out.println( obj.next( 5 ) );
    }

    /** Initialize your data structure here. */
    public MovingAverageArray(int size) {
        this.size = size;
        this.window = new int[size];
    }
    
    //7 8 9
    public double next(int val) {
        sum -= window[i%size];
        window[i%size] = val;
        sum += val;
        i++;
        if(i < size)
            return (sum/i);
        return sum/size;
    }
    public double nextSlightlyNaiveComparedToAbove(int val) {
        if(i < size)
        {
            window[i++] = val;
            sum += val;
            return sum/i;
        }
        else
        {
            sum -= window[i%size];
            window[i%size] = val;
            sum += val;
            i++;
            return sum/size; 
        }
    }
}

/**
 * Your MovingAverage object will be instantiated and called as such:
 * MovingAverage obj = new MovingAverage(size);
 * double param_1 = obj.next(val);
 */