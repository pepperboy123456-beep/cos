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
package math.poweroffour_lc342.rev2;

/**
 * @author aftabhassan
 *
 */
public class Method2_IterativeKeepDividing {
    
    public boolean isPowerOfFour(int n) {
        
        // without this check, the following while loop, will go into an infinite loop
        if(n <= 0)
            return false;
        
        while(n %4 == 0)
            n /= 4;
        
        return (n == 1);
    }
}