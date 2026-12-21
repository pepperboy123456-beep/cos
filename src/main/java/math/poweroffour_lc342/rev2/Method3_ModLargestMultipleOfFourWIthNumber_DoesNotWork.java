/*
 * Method1_ModLargestMultipleOfThreeWIthNumber.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package math.poweroffour_lc342.rev2;

/**
 * @author aftabhassan
 *
 */
public class Method3_ModLargestMultipleOfFourWIthNumber_DoesNotWork {
    
    public static void main(String[] args) {
        Method3_ModLargestMultipleOfFourWIthNumber_DoesNotWork obj = new Method3_ModLargestMultipleOfFourWIthNumber_DoesNotWork();
        
        System.out.println(obj.isPowerOfFour(2));
    }
    
    public boolean isPowerOfFour(int n) {
       int largestMultipleOfFour = (int) Math.pow( 4, (int)(Math.log(0x7fffffff) / Math.log(4)) );
       
       if(n > 0 && ((n & (n - 1)) == 0) && (largestMultipleOfFour%n == 0))
           return true;
       
       return false;
    }
}
