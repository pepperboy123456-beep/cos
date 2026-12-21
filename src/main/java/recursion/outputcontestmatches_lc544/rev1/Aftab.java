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
public class Aftab {
    public static void main(String[] args) {
        
        Aftab obj = new Aftab();
        
        System.out.println(obj.findContestMatch(8));
    }
    
    public String findContestMatch(int n) {
        
        String[] strArr = new String[n];
        
        for(int i = 0;i<n;i++)
            strArr[i] = String.valueOf(i+1);
        return findContestMatch(n, strArr);
    }
    
    public String findContestMatch(int n, String[] strArr) {
        
        if(n == 1)
            return strArr[0];
            
        String[] nextStrArr = new String[strArr.length/2];
        
        int i = 0;
        while( i < strArr.length/2)
        {
            nextStrArr[i] = "(" + strArr[i] + "," + strArr[n-1-i] + ")";
            i++;
        }
        
        return findContestMatch(n/2, nextStrArr);
    }
}
