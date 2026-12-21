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
package intervals.busiesttimeinthemall.rev1;

import java.util.ArrayList;
import java.util.Collections;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    ArrayList<MallEntry> entries;
    
    /**
     * 
     */
    public Solution() {
        
        entries = new ArrayList<>();
    }
    
    public static void main( String[] args ) {
        Solution obj = new Solution();
        
        obj.populateData();
        System.out.println( obj.busiestTime(obj.entries) );
    }
    
    public void populateData()
    {   
        
    }
    
    public int[] busiestTime(ArrayList<MallEntry> entries)
    {
        int[] output = new int[2];
        int runningCount = 0;
        int maxCount = 0;
        
        Collections.sort( entries );
        
        for(int i = 0;i<entries.size();i++)
        {
            MallEntry entry = entries.get( i );
            if(entry.type.equals( "enter" ))
            {
                runningCount += entry.count;
                
                if(runningCount > maxCount)
                {
                    maxCount = runningCount;
                    output[0] = entry.time;
                    
                    if(i == entries.size() - 1)
                        output[1] = output[0];
                    else
                        output[1] = output[i+1];
                }
            }
            
            else if(entry.type.equals( "exit" ))
            {
                runningCount -= entry.count;
            }
        }
        
        return output;
    }
}

class MallEntry implements Comparable<MallEntry>
{
    int time;
    int count;
    String type;
    
    /**
     * 
     */
    public MallEntry(int time, int count, String type) {
        this.time = time;
        this.count = count;
        this.type = type;
    }
    
    @Override
    public int compareTo(MallEntry e)
    {
        return this.time - e.time;
    }
}