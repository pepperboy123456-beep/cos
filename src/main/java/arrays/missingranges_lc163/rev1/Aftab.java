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
package arrays.missingranges_lc163.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    
    public static void main( String[] args ) {
        Aftab obj = new Aftab();
        
        int[] a = {};
        System.out.println( obj.findMissingRanges( a, -3, -1 ) );
    }
    
    public List<String> findMissingRanges(int[] nums, int lower, int upper) {
        
        List<String> output = new ArrayList<>();
        
        int start = lower;
        int end = upper;
        for(int i = 0;i<nums.length;i++)
        {
            end = nums[i];
            
            if((end-start) == 2)
                output.add(String.valueOf(end-1));
            else if( (end-start) > 2)
                output.add(String.format("%s->%s", start+1, end-1));
            
            start = end;
        }
 
        end = upper;
        if( (end == start) )
        {
            if(nums.length == 0)
                output.add(String.valueOf(end));
        }
            
        else
        {
            if(start == lower)
                output.add(String.format("%s->%s", start, end));
            else
                output.add(String.format("%s->%s", start+1, end));
        }
                    
        return output;
    }
}
