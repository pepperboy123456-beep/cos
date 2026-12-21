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
public class Method4_Log {
    
    public static void main(String[] args) {
        Method4_Log obj = new Method4_Log();
        
        System.out.println(obj.isPowerOfFour(17));
    }
    
    public boolean isPowerOfFour(int n) {
        double log = Math.log(n)/Math.log(4);
        System.out.println(log);
        
        return (int)log == log;
    }
}
