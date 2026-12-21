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
public class PracticeIterative {
    public static void main(String[] args) {
        
        PracticeIterative obj = new PracticeIterative();
        
        System.out.println(obj.findContestMatch(4));
    }
    
    public String findContestMatch(int n) {
        
        String[] thisRound = new String[n];
        for(int i = 0;i<n;i++)
            thisRound[i] = String.valueOf(i+1);
        String[] nextRound = new String[n/2];
        
        while(n>2)
        {
            for(int i = 0;i<n/2;i++)
            {
                nextRound[i] = "("+thisRound[i]+","+thisRound[n-1-i]+")";               
            }
            
            for(int i = 0;i<n/2;i++)
                thisRound[i] = nextRound[i];
            n/=2;
        }
        
        String output = "(";
        for(int i = 0;i<n;i++)
            output += thisRound[i] +",";
        output = output.substring(0, output.length()-1);
        output += ")";
        return output;
    }
}
