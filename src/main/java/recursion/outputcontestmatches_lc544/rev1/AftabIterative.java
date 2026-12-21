/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package recursion.outputcontestmatches_lc544.rev1;

/**
 * @author aftabhassan
 *
 */
public class AftabIterative {
    public static void main(String[] args) {
        
        AftabIterative obj = new AftabIterative();
        
        System.out.println(obj.findContestMatch(4));
    }
    
    public String findContestMatch(int n) {
        
        String[] thisRound = new String[n];
        for(int i = 0;i<thisRound.length;i++)
            thisRound[i] = String.valueOf(i+1);
        String[] nextRound = new String[thisRound.length/2];
        n = thisRound.length/2;
        
        while(n >= 1)
        {
            for(int i = 0;i<n;i++)
                nextRound[i] = "(" + thisRound[i] + "," + thisRound[n*2-1-i] + ")";
            
            for(int i = 0;i<n;i++)
                thisRound[i] = nextRound[i];
                    
            n /= 2;
         }
        
        return thisRound[0]; 
    }

}
