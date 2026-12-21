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
public class Practice2 {
    
    public static void main(String[] args) {
        Practice2 obj = new Practice2();
        
        System.out.println(obj.findNthDigit(328713981));
    }
    
    public int findNthDigit(int n) {
        
       int start = 1;
       int digits = 1;
       long numbers = 9;
       
       while(n > (digits*numbers))
       {
           n -= (digits*numbers);
           
           digits++;
           start *= 10;
           numbers *= 10;
       }
       
       int offset = (n-1)/digits;//the n-1 here is similar to the minheap/maxheap implementation reason
       int correctNumber = start + offset;
       n -= offset*digits;
       String correctNumberString = String.valueOf(correctNumber);
       return correctNumberString.charAt(n-1) - '0';       
    }
}
