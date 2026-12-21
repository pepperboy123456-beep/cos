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
package math.powerofthree_lc326.rev2;

/**
 * @author aftabhassan
 *
 */
public class Method1_ModLargestMultipleOfThreeWIthNumber {
    
    public static void main(String[] args) {
        Method1_ModLargestMultipleOfThreeWIthNumber obj = new Method1_ModLargestMultipleOfThreeWIthNumber();
        
        System.out.println(obj.isPowerOfThree(4));
    }
    
    public boolean isPowerOfThree(int n) {
       int largestMultipleOfThree = (int) Math.pow( 3, (int)(Math.log(0x7fffffff) / Math.log(3)) );
       
       if(n > 0 && (largestMultipleOfThree%n == 0))
           return true;
       
       return false;
    }
}
