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
public class Practice3 {
    
    public static void main(String[] args) {
        Practice3 obj = new Practice3();
        
        System.out.println(obj.findNthDigit(2147483647));
    }
    
    public int findNthDigit(int n) {
        int start = 1;
        int digits = 1;
        long count = 9;
        
        while(n > (digits*count))
        {
            n -= (digits*count);
            digits++;
            start += count;
            count *= 10;            
        }
        
        int offset = (n-1)/digits;
        start += offset;
        String val = String.valueOf(start);
        return Integer.valueOf(val.charAt((n-1)%digits)-'0');
    }
}
