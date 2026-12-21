/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package math.nthdigit_lc400.rev2;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        System.out.println(obj.findNthDigit(210));
    }
    
    public int findNthDigit(int n) {
        
        int digits = 1;//1 2 3 4
        long count = 9;//9 90 900 9000
        int start = 1;//1 10 100 1000
        while( n > (digits * count) )
        {
            n -= (digits * count);
            
            start *= 10;
            digits++;
            count *= 10;
        }
        
        int add = (n-1)/digits;
        start += add;
        String s = String.valueOf(start); 
        return s.charAt((n-1)%digits) - '0';
        
    }
}
