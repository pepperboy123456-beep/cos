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
package arrays.findthecelebrity_lc277.rev2;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.findCelebrity(2));
    }
    
    public int findCelebrity(int n) {
      
        int candidate = 0;
        
        for(int i = 0;i<n;i++)
        {
            if(knows(candidate, i))
                candidate = i;
        }
        
        for(int i = 0;i<n;i++)
        {
            // Without this check, 0 knows 1; 1 knows 0. won't work
            if(i!= candidate && knows(candidate, i))
                return -1;
            
            // Without this check, 0 does not know 1; 1 does not know 0. won't work
            if(i!= candidate &&  !knows(i, candidate))
                return -1;
        }
        
        return candidate;
    }
    
    // a knows b
    boolean knows(int a, int b)
    {
        //0 knows 1; 1 does not know 0.
        if(a == 0 && b == 1)
            return true;
        
        if(b == 0 && a == 1)
            return false;
        
        return true;
    }
}
