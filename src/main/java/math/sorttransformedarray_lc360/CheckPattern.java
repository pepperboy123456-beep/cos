/*
 * CheckPattern.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package math.sorttransformedarray_lc360;

/**
 * @author aftabhassan
 *
 */
public class CheckPattern {
    public static void main(String[] args) {
        CheckPattern obj = new CheckPattern();
                
        obj.test();        
    }
    
    public void test()
    {
        int a = 1, b = 3, c = 5;
        for(int x= -5;x<=5;x++)
        {
            System.out.println("x =="+x+",val ==" + compute(x, a, b, c));
        }
        
        System.out.println("");
        a=-1;
        for(int x= -5;x<=5;x++)
        {
            System.out.println("x =="+x+",val ==" + compute(x, a, b, c));
        }
    }
    
    public int compute(int x, int a, int b, int c)
    {
        return a*x*x + b*x + c;
    }
}
