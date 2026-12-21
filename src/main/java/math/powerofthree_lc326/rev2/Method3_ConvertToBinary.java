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
public class Method3_ConvertToBinary {
    
    public static void main(String[] args) {
        Method3_ConvertToBinary obj = new Method3_ConvertToBinary();
                        
        obj.test();
        
        System.out.println(obj.isPowerOfThree(4));
    }
    
    public void test()
    {
        for(int i = 0;i<100000;i++)
        {
            if(isPowerOfThree(i))
                System.out.println("i=="+i+","+Integer.toString(i, 3));
        }
    }
    
    public boolean isPowerOfThree(int n) {
        return Integer.toString(n, 3).matches("10*");
    }
}
