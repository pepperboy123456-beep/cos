/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package math.dividetwointegers_lc29.rev1;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main(String[] args) {
        
    }
    
    public int divide(int dividend, int divisor)
    {
        if (divisor == 0 || (dividend == Integer.MIN_VALUE && divisor == -1))
            return Integer.MAX_VALUE;
        
        int sign = ((dividend < 0) ^ (divisor < 0)) ? -1 : 1;
        long ldividend = Math.abs((long) dividend);
        long ldivisor = Math.abs((long) divisor);
        
        int res = 0;
        while (ldividend >= ldivisor)
        { 
            long temp = ldivisor, multiple = 1;
            
            while (ldividend >= (temp << 1))
            {
                temp <<= 1;
                multiple <<= 1;
            }
            
            ldividend -= temp;
            res += multiple;
        }
        
        return sign == 1 ? res : -res; 
    }
}
