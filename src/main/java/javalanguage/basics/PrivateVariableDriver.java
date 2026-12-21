/*
 * PrivateVariableDriver.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics;

/**
 * @author aftabhassan
 *
 */
public class PrivateVariableDriver {
    public static void main(String[] args) {
        
    }
    
    public void testPrivateVariableFactory()
    {
        PrivateVariableFactory factory = new PrivateVariableFactory("member1", 5);
        
        /* If it's a non-private member, you can access it directly */
        System.out.println(factory.member1);
        
        /* If it's a private member, you have create a public getter, and then access it */
//        System.out.println(factory.member2);
        System.out.println(factory.getMember2());
    }
}
