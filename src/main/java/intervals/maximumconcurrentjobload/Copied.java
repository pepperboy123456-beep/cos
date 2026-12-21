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
package intervals.maximumconcurrentjobload;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 * http://www.zrzahid.com/maximum-number-of-overlapping-intervals/
 */
public class Copied {
    public static void main(String[] args) {
        
        Job[] jobs = { new Job(3, 7, 4), new Job(1, 3, 6), new Job(4, 9, 5), new Job(3, 4, 2), new Job(10, 11, 11) };
        
        Copied obj = new Copied();
        
        System.out.println(obj.maxLoad(jobs));
    }
    
    public int maxLoad(Job[] jobs){
        int maxLoad = 0;
        int curLoad = 0;
        
        Job[] start = Arrays.copyOf(jobs, jobs.length);
        Job[] end = Arrays.copyOf(jobs, jobs.length);
        
        Arrays.sort(start, new Comparator<Job>() {

            @Override
            public int compare(Job o1, Job o2) {
                return Integer.compare(o1.start, o2.start);
            }
        });
        Arrays.sort(end, new Comparator<Job>() {

            @Override
            public int compare(Job o1, Job o2) {
                return Integer.compare(o1.end , o2.end);
            }
        });
        
        int i = 0, j = 0;
        while(i < start.length && j < end.length){
            if(start[i].start <= end[j].end){
                curLoad += start[i].weight;
                maxLoad = Math.max(maxLoad, curLoad);
                i++;
            }
            else{
                curLoad -= end[j].weight;
                j++;
            }
        }
        
        return maxLoad;
    }
}
