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
public class HitCounter_BinarySearch {

    public ArrayList<Integer> al;
    
    public static void main(String[] args) {
        
        HitCounter_BinarySearch counter = new HitCounter_BinarySearch();
                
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
    public HitCounter_BinarySearch()
    {
        al = new ArrayList<>();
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
        int start = binarySearchfindJustGreaterThanOrEqualToKey(0, al.size()-1, timestamp-300+1);
        int end = binarySearchfindJustLessThanOrEqualToKey(0, al.size()-1, timestamp);
        
        if(start == Integer.MAX_VALUE || end == Integer.MIN_VALUE)
            return 0;
        
        return (end-start+1);
    }
    
    /* find index that holds the value that is just less than, or equal to key */
    public int binarySearchfindJustLessThanOrEqualToKey(int low, int high, int key)
    {
        if(low > high)
            return Integer.MIN_VALUE;
        
        int mid = (low + high)/2;
        
        if(al.get(mid) == key)
        {
            int current = al.get(mid);
            while(mid < al.size() && al.get(mid) == current)
                mid++;
            if(mid == al.size() || (al.get(mid) != current))
                return mid-1;
            return mid;
        }
        else if(al.get(mid) > key)
            return binarySearchfindJustLessThanOrEqualToKey(low, mid-1, key);
        else
        {
            int current = al.get(mid);
            int tryBetter = binarySearchfindJustLessThanOrEqualToKey(mid+1, high, key);
            
            if(tryBetter == Integer.MIN_VALUE || current>al.get(tryBetter))
            {
                while(mid < al.size() && al.get(mid) == current)
                    mid++;
                if(mid == al.size() || (al.get(mid) != current))
                    return mid-1;
                return mid;
            }
                
            return tryBetter;
        }
    }
    
    /* find index that holds the value that is just greater than, or equal to key */
    public int binarySearchfindJustGreaterThanOrEqualToKey(int low, int high, int key)
    {
        if(low > high)
            return Integer.MAX_VALUE;
        
        int mid = (low + high)/2;
        
        if(al.get(mid) == key)
        {
            int current = al.get(mid);
            while(mid >= 0 && al.get(mid) == current)
                mid--;
            if(mid < 0 || (al.get(mid) != current))
                return mid+1;
            return mid;
        }
        else if(al.get(mid) > key)
        {
            int current = al.get(mid);
            int tryBetter = binarySearchfindJustGreaterThanOrEqualToKey(low, mid-1, key);
            
            if(tryBetter == Integer.MAX_VALUE || al.get(tryBetter)>current)
            {
                while(mid >= 0 && al.get(mid) == current)
                    mid--;
                if(mid < 0 || (al.get(mid) != current))
                    return mid+1;
                return mid;
            }
            return tryBetter;
        }
            
        else
            return binarySearchfindJustGreaterThanOrEqualToKey(mid+1, high, key);
    }
    
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter obj = new HitCounter();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */