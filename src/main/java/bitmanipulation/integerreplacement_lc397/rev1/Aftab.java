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
package bitmanipulation.integerreplacement_lc397.rev1;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        
    }
    
    public int integerReplacement(int n) {
        if(n == 1)
            return 0;
        
        if(n%2 == 0)
            return 1 + integerReplacement(n/2);
        else
        {
            return 1 + Math.min(integerReplacement(n-1), integerReplacement(n+1));
        }
        
    }
}
