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
public class Practice2 {

    public static void main( String[] args ) {
        Practice2 obj = new Practice2();
        
        int[] digits = {9,9,1,9};
//        int[] digits = {9,9,9,9};
        obj.print( obj.plusOne( digits ) );
    }
    
    public int[] plusOne(int[] digits) {
       int[] output = new int[digits.length+1];
       
       int i = digits.length-1;
       while(i>=0 && digits[i] == 9)
           i--;
       
       if(i>=0)
       {
           output[i+1] = digits[i]+1;
           i--;
           while(i>=0)
           {
               output[i+1] = digits[i];
               i--;
           }               
       }           
       else
           output[0] = 1;
       
       return output[0] == 1?output:Arrays.copyOfRange(output, 1, output.length);
    }
    
    public void print(int[] a)
    {
        for(int i : a)
            System.out.print( i + " ");
        System.out.println( "" );
    }
}
