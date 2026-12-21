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
package recursion.towerofhanoi;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        obj.towerOfHanoi();
    }
    
    public void towerOfHanoi()
    {
        towerOfHanoiHelper("source", "destination", "intermediate", 3);
    }
    
    public void towerOfHanoiHelper(String source, String destination, String intermediate, int n)
    {
        if(n == 0)
            return;
        
        towerOfHanoiHelper(source, intermediate, destination, n-1);
        System.out.println("Move from " + source + " to " + destination );
        towerOfHanoiHelper(intermediate, destination, source, n-1);
    }
}
