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
package binarysearch.sqrt_x_lc69.rev0;

/**
 * @author aftabhassan
 *
 */
public class LogAftabWithLong {
    public static void main(String[] args) {
        LogAftabWithLong obj = new LogAftabWithLong();
        
        System.out.println(obj.mySqrt( 122 ));
    }
    
    public int mySqrt(int x) {
        if(x == 0)
            return 0;
            
        return mySqrt(x, 1, x);
    }
    
    /* Only two cases where we get the answer - Imagine you world consisted only of numbers [100-120]*/
    public int mySqrt(int x, long low, long high) {
        
        long mid = low + (high - low)/2;
        
        /* Case 1 : Number x is a perfect square, eg 100 */
        if(mid * mid == x )
            return (int)mid;
        
        /* Case 2 : Number x is not a perfect square, eg 101-120 */
        if( ( (mid * mid) < x) && (((mid+1)*(mid+1)) > x) )
            return (int)mid;
        
        if( ((mid * mid) < x) )
            return mySqrt(x, mid+1, high);
            
        return mySqrt(x, low, mid-1);    
    }
}
