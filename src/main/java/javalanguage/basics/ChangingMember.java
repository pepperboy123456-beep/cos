/*
 * ChangingMember.java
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
public class ChangingMember {
    
    int i = 1;
    
    public static void main(String[] args) {
        ChangingMember obj = new ChangingMember();
        
        System.out.println(obj.i);
        
        obj.test();
        obj.test1();
        obj.test2();
        
        System.out.println(obj.i);
    }
    
    public void test()
    {
        i++;
    }
    
    public void test1()
    {
        i++;
    }
    
    public void test2()
    {
        i++;
    }
}   
