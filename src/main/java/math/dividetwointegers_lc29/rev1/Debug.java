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
public class Debug {
    public static void main(String[] args) {
        Debug obj = new Debug();
        
        System.out.println(obj.divide(-2147483648, -1));
    }
    
    public int divide(int dividend, int divisor) {
        
        int sign = 1;
        if((dividend < 0) ^ (divisor < 0))
            sign = -1;
        
//        if (divisor == 0 || (dividend == Integer.MIN_VALUE && divisor == -1))
//            return Integer.MAX_VALUE;
        
        if (divisor == 0 )
            return Integer.MAX_VALUE;
        
//        if (dividend == Integer.MIN_VALUE && divisor == 1)
//            return Integer.MIN_VALUE;
        
        long lDividend = Math.abs((long)(dividend));
        long lDivisor = Math.abs((long)(divisor));
        
//        int lDividend = Math.abs(dividend);
//        int lDivisor = Math.abs(divisor);
        
        int quotient = 0;        
        while(lDividend >= lDivisor)
        {
            int quotientHere = 1;
            long temp = lDivisor;
            
            while(lDividend >= (temp << 1))
            {
                temp <<= 1;
                quotientHere <<= 1;
            }
            
            lDividend -= temp;
            quotient += quotientHere;
        }
        
        return (sign>0)?quotient:(quotient*-1);
    }
}
