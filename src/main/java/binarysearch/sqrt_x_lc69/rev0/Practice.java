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
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.mySqrt( 36 ));
    }
    
    public int mySqrt(int x) {
        if(x == 0)
            return 0;
            
        return mySqrt(x, 1, x);
    }
    
    /* Only two cases where we get the answer - Imagine you world consisted only of numbers [100-120]*/
    public int mySqrt(int x, long low, long high) {
        
        // It has to be high, because of our convention, where if a number is not a perfect square,
        // then, we take the smaller number, eg Math.sqrt(26) == 5, not 6.
        // Even Math.sqrt(35) == 5, not 6
        if(low >high)
            return (int)high;
        
        long mid = low + (high - low)/2;
        
        /* Case 1 : Number x is a perfect square, eg 100 */
        if(mid * mid == x )
            return (int)mid;
       
        else if( ((mid * mid) < x) )
            return mySqrt(x, mid+1, high);
            
        return mySqrt(x, low, mid-1);    
    }
}
