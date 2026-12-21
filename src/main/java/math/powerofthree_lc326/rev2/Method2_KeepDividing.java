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
public class Method2_KeepDividing {
    
    public static void main(String[] args) {
        Method2_KeepDividing obj = new Method2_KeepDividing();
        
        System.out.println(obj.isPowerOfThree(4));
    }
    
    public boolean isPowerOfThree(int n) {
        
        if(n == 0)
            return false;
        
        while(n%3 == 0)
            n /= 3;
       
       return n==1;
    }
}
