/*
 * TestingLimits.java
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
 *
 */
public class TestingLimits {
    public static void main(String[] args) {
        TestingLimits obj = new TestingLimits();
        
        obj.printLimits();
    }
    
    public void printLimits()
    {
        System.out.println("Integer.MIN_VALUE : " + Integer.MIN_VALUE);
        System.out.println("Integer.MIN_VALUE + 1: " + (Integer.MIN_VALUE + 1));
        System.out.println("Integer.MIN_VALUE - 1: " + (Integer.MIN_VALUE - 1));
        
        System.out.println(""); 
        
        System.out.println("Integer.MAX_VALUE : " + Integer.MAX_VALUE);
        System.out.println("Integer.MAX_VALUE + 1: " + (Integer.MAX_VALUE + 1));
        System.out.println("Integer.MAX_VALUE - 1: " + (Integer.MAX_VALUE - 1));
        
        System.out.println("");
        
        System.out.println("Summary : It basically wraps around ");
        System.out.println("          -inf -1 == + inf" );
        System.out.println("          +inf +1 == - inf" );
    }
}
