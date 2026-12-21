/*
 * CheckIfANumberIsAPerfectSquare.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.perfectsquares_lc279.rev1;

/**
 * @author aftabhassan
 *
 */
public class CheckIfANumberIsAPerfectSquare {
    public static void main(String[] args) {
        CheckIfANumberIsAPerfectSquare obj = new CheckIfANumberIsAPerfectSquare();
        
        obj.printInteger();
        obj.printDouble();
    }
    
    public void printInteger()
    {
        for(int i = 0;i<1000;i++)
        {
            if( (int)(Math.sqrt(i)) == Math.sqrt(i))
                System.out.println(i);
        }
    }
    
//    https://stackoverflow.com/questions/44749255/detect-if-a-double-is-a-perfect-square-in-java
    public void printDouble()
    {
        for(double i = 0;i<1000;i++)
        {
            if( isPerfectDouble(i) )
                System.out.println(i);
        }
        System.out.println("random");
        System.out.println(isPerfectDouble(6.25));
    }
    public boolean isPerfectDouble( double i )
    {
        if (Double.isInfinite(i)) {
            return false;
        }
        double sqrt = Math.sqrt(i);
        return sqrt == Math.floor(sqrt) && sqrt*sqrt == i;
    }
}
