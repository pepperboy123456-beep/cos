/*
 * Method1_ModLargestPowerOfFourWithInput.java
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
public class Method1_ModLargestPowerOfFourWithInput {
    public static void main(String[] args) {
        
    }
    
    /*
     * The basic idea is from power of 2,
     * We can use "n&(n-1) == 0" to determine if n is power of 2.
     * 
     * For power of 4, the additional restriction is that in binary form, the only "1" should always located at
     * the odd position.
     * For example, 4^0 = 1, 4^1 = 100, 4^2 = 10000.
     * So we can use "num & 0x55555555==num" to check if "1" is located at the odd position.
     * 
     * Hex value : 55555555
     * Binary : 0101 0101 0101 0101 0101 0101 0101 0101
     */
    public boolean isPowerOfFour(int num) {        
        return (num > 0) && ((num & (num - 1)) == 0) && ((num & 0x55555555) == num);       
    }
}
