/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.plusone_lc66.rev2;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Aftab {

    public static void main( String[] args ) {
        Aftab obj = new Aftab();
        
        int[] digits = {9,9} ;
        obj.print( obj.plusOne( digits ) );
    }
    
    public int[] plusOne(int[] digits) {
        int[] output = new int[digits.length+1];
        
        int carry = 1;
        for(int i = digits.length-1;i>=0;i--)
        {
            output[i+1] = (digits[i] + carry)%10;
            carry = (digits[i] + carry)/10;
        }
        output[0] = carry;
        
        if(output[0] == 0)
            return Arrays.copyOfRange( output, 1, output.length );       
        return output;
    }
    
    public void print(int[] a)
    {
        for(int i : a)
            System.out.print( i + " ");
        System.out.println( "" );
    }
}
