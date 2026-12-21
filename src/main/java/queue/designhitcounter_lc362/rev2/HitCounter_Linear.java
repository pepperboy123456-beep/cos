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

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class HitCounter_Linear {

    ArrayList<Integer> al = new ArrayList<>();
    
    public static void main(String[] args) {
        
        HitCounter_Linear counter = new HitCounter_Linear();
                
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
        
    /** Initialize your data structure here. */
    public HitCounter_Linear()
    {
        
    }
    
    /** Record a hit.
        @param timestamp - The current timestamp (in seconds granularity). */
    public void hit(int timestamp)
    {   
        al.add(timestamp);
    }
    
    /** Return the number of hits in the past 5 minutes.
        @param timestamp - The current timestamp (in seconds granularity). */
    public int getHits(int timestamp)
    {        
        //+1 for start, because the timestamp, when you do getHits is also counted from the examples
        //in question, so, upon counting that as well, if you want only 300 second, then, the time at
        //(timestamp-300) should not be counted
        int start = findStartPoint( timestamp-300 + 1);
        int end = findEndPoint( timestamp );
        
        if(start == Integer.MAX_VALUE || end == Integer.MAX_VALUE)
            return 0;
        
        return (end- start + 1);
    }
    
    public int findStartPoint( int key )
    {
        for(int i = 0;i<al.size();i++)
        {
            if(al.get(i) >= key)
                return i;
        }
        
        return Integer.MAX_VALUE;
    }
    
    public int findEndPoint( int key )
    {
        for(int i = al.size()-1;i>=0;i--)
        {
            if(al.get(i) <= key)
                return i;
        }
        return Integer.MAX_VALUE;
    }
       
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter obj = new HitCounter();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */