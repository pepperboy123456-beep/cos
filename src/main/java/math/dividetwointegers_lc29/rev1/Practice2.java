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
public class Practice2 {
    public static void main(String[] args) {
        Practice2 obj = new Practice2();
        
        System.out.println(obj.divide(10, 3));
    }
    
    public int divide(int dividend, int divisor) {
        
//        if(divisor == 0)
//            return Integer.MAX_VALUE;
        if (divisor == 0 || (dividend == Integer.MIN_VALUE && divisor == -1))
            return Integer.MAX_VALUE;
        
        int sign = 1;
        if(dividend<0 ^ divisor<0)
            sign = -1;
        
        long lDividend = Math.abs((long)(dividend));
        long lDivisor = Math.abs((long)(divisor));
                    
        int quotient = 0;
        
        // TLE
//        while(lDividend >= lDivisor)
//        {
//            int factor = 1;
//            int quotientHere = 0;
//            while(lDividend >= (lDivisor*factor))
//            {
//                quotientHere = factor;
////                factor *= 2;
//                factor <<= 1;
//            }
//            
//            quotient += quotientHere;
//            lDividend -= (lDivisor*quotientHere);
//        }
        
        long temp = lDivisor;
        while(lDividend >= lDivisor)
        {
            int quotientHere = 1;
            while(lDividend >= (lDivisor<<1))
            {
                lDivisor <<= 1;
                quotientHere <<= 1;
            }
            quotient += quotientHere;
            lDividend -= lDivisor;
            lDivisor = temp;
        }
        
        return quotient*sign;
    }
}
