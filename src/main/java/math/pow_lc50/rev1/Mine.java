/*
 * Mine.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package math.pow_lc50.rev1;

/**
 * @author aftabhassan
 * https://stackoverflow.com/questions/45341235/runtime-complexity-of-my-power-method
 */
public class Mine {
    public static void main(String[] args) {
        Mine obj = new Mine();
        
        System.out.println("If you get a negative exponent, doing 1/pow(x, -n) works mostly,"
                + "except in the one case where n==Integer.MIN_VALUE, because"
                + "-(-2147483648) == +2147483648, but such a number does not exist in the"
                + " positive side, since numbers on the positive side, lie between 0 and 2147483647."
                + "So -(-2147483648) is actually -2147483648 itself, and so this process results in a SO error."
                + "So one thing you could do is do 1/x * 1/pow(x, Integer.MIN_VALUE + 1)");
        System.out.println(obj.myPow(2, 31));
    }
    
    public double myPow(double x, int n) {
        
        if(n == 0)
            return 1;
        
        if(n == Integer.MIN_VALUE)
        {
            if(x == 1 || x == -1)
                return 1;
            return 0;
        }
            
        
        if(n < 0)
            return 1/myPow(x, -n);
        
        if(n%2 == 0)
            return myPow( x * x, n/2 );
        else
            return x * myPow( x, n-1 );
    }
          
}
