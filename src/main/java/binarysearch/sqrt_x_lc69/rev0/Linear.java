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
public class Linear {
    public static void main(String[] args) {
        Linear obj = new Linear();
        
        System.out.println(obj.mySqrt(2));
    }
    
    public int mySqrt(int x) {
        for(int i = 0;i<=x;i++)
        {
            if( i *i == x)
                return i;
                
            if( i *i > x)
                return (i-1);
        }
        return 5;
    }
}
