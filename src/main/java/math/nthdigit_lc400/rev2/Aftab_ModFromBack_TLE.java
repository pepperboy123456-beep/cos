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
public class Aftab_ModFromBack_TLE {
    
    public static void main(String[] args) {
        Aftab_ModFromBack_TLE obj = new Aftab_ModFromBack_TLE();
        
        System.out.println(obj.findNthDigit(11));
    }
    
    public int findNthDigit(int n) {
        
        int digit = 0;
        int i = 1;
        for(;i<=Integer.MAX_VALUE;i++)
        {
            int num = i;
            int digitHere = 0;
            while( num > 0)
            {
                digitHere++;
                digit++;
                num/=10;
            }
            
            if(digit >= n)
            {
                digit -= digitHere;
                break;
            }
                
        }
        
        String num = String.valueOf(i);
        
        return num.charAt(n-digit-1)-'0';
    }
}
