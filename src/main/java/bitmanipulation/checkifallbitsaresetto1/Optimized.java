/*
 * Linear.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package bitmanipulation.checkifallbitsaresetto1;

/**
 * @author aftabhassan
 *
 */
public class Optimized {
    public static void main(String[] args) {
        
    }
    
    public boolean checkIfAllBitsSetToOne(int n)
    {
        if(n == 0)
            return false;
        
        if(n == Integer.MAX_VALUE)
            return true;
        
        n++;
        
        if(Integer.bitCount(n) == 1)
            return true;
        return false;
    }
}
