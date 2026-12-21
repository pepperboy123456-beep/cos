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
public class LogAftab {
    public static void main(String[] args) {
        LogAftab obj = new LogAftab();
        
        System.out.println(obj.mySqrt( 2 ));
        System.out.println("done");
    }
    
    public int mySqrt(int x) {
        if(x == 0)
            return 0;
            
        return mySqrt(x, 1, x);
    }
    
    /* Only two cases where we get the answer - Imagine you world consisted only of numbers [100-120]*/
    public int mySqrt(int x, int low, int high) {
        
        int mid = low + (high - low)/2;
        
        /* Case 1 : Number x is a perfect square or it's division truncates to the perfect square 
         * Eg 100 and 101-109 */
        if(mid == x/mid)
            return mid;
        
        /* Case 2 : Number x is not a perfect square 
         * Eg 110-120 */
        if( ( (mid < x/mid) ) && (mid+1 > x/(mid+1)) )
            return mid;
        
        if( (mid > x/mid) )
            return mySqrt(x, low, mid-1);
        
        return mySqrt(x, mid+1, high);
    }
}
