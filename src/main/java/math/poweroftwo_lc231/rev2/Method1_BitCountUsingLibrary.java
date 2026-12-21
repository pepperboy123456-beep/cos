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
package math.poweroftwo_lc231.rev2;

/**
 * @author aftabhassan
 *
 */
public class Method1_BitCountUsingLibrary {
    
    public boolean isPowerOfTwo(int n) {
        // This is needed for -2147483648 case
        if(n < 0)
            return false;
        
        if(Integer.bitCount(n) == 1)            
            return true;        
        return false;
    }
    
    
}