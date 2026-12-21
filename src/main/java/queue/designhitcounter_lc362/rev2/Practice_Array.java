/*
 * HitCounter.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package queue.designhitcounter_lc362.rev2;

/**
 * @author aftabhassan
 *
 */
public class Practice_Array {

    public int[] bucket;
    public int[] count;
    
    public Practice_Array() {
        bucket = new int[300];
        count = new int[300];
    }
        
    public static void main(String[] args) {
        
        Practice_Array counter = new Practice_Array();
                
        // hit at timestamp 1.
        counter.hit(1);

        // hit at timestamp 2.
        counter.hit(2);

        // hit at timestamp 3.
        counter.hit(3);

        // get hits at timestamp 4, should return 3.
        System.out.println(counter.getHits(4));

        // hit at timestamp 300.
        counter.hit(300);

        // get hits at timestamp 300, should return 4.
        System.out.println(counter.getHits(300));

        // get hits at timestamp 301, should return 3.
        System.out.println(counter.getHits(301)); 
    
    }
    
    /** Record a hit.
        @param timestamp - The current timestamp (in seconds granularity). */
    /*
     * Basically,
     * in bucket array
     * 0 holds 0, 300, 600, 900
     * 1 holds 1, 301, 601, 901
     * 70 holds 70, 370, 670, 970
     * 299 holds 299, 599, and so on
     * 
     * in count array
     * count[index] holds how many hits, because it is possible that you may have two hits at instant 1,
     * although the example in question doesn't given this out.
     */
    public void hit(int timestamp) {
        int index = timestamp%300;
        if(bucket[index] == timestamp)
        {
            count[index]++;
        }
        else
        {
            bucket[index] = timestamp;
            count[index] = 1;//reinitialize to 1, since it's the earlier bucket[index] was 300 less
        }
    }
    
    /** Return the number of hits in the past 5 minutes.
        @param timestamp - The current timestamp (in seconds granularity). */
    public int getHits(int timestamp) {
        int total = 0;
        for(int i = 0;i<300;i++)
        {
            // < not, <= because, if timestamp==301, then 301 should be considered not 1
            if (timestamp - bucket[i] < 300)
                total += count[i];
        }
        return total;
    }
}
