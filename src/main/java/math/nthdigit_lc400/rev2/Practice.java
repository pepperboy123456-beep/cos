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
public class Practice {
    
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.findNthDigit(9));
    }
    
    public int findNthDigit(int n) {
        
        int digits = 1;
        long numbers = 9;/* Note : This has to be long and not int */
        int start = 1;
        while(true)
        {
//            if(n >= (digits*numbers))
            if(n > (digits*numbers))
            {
//                System.out.println(n);
                n -= (digits*numbers);
                digits++;
                numbers *= 10;
                start *= 10;
            }
            else
                break;
        }
        
        // Having it as if(n >= (digits*numbers)) above, and adding this check, does not help
        // because, it always has to be offset from a number of the form 1*Math.pow(10, x) -> 1/10/100/1000
//        if(n == 0)
//        {
//            String s = String.valueOf(n);        
//            return s.charAt(0)-'0';
//        }
        
        int offset = (n-1)/digits;
        int number = start + offset;
        String s = String.valueOf(number);        
        return s.charAt((n-1)%digits) - '0';
    }
}
