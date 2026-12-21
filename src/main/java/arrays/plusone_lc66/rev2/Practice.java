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

/**
 * @author aftabhassan
 *
 */
public class Practice {

    public static void main( String[] args ) {
        Practice obj = new Practice();
        
        int[] digits = {9,9,1,9} ;
        obj.print( obj.plusOne( digits ) );
    }
    
    public int[] plusOne(int[] digits) {
        
        int i = digits.length-1;
        
        while(i>=0 && digits[i] == 9)
        {
            digits[i] = 0;
            i--;
        }
            
        
        if(i >= 0)
            digits[i] += 1;
        else
        {
            int[] output = new int[digits.length+1];
            output[0] = 1;
            return output;
        }
        
        return digits;
    }
    
    public void print(int[] a)
    {
        for(int i : a)
            System.out.print( i + " ");
        System.out.println( "" );
    }
}
