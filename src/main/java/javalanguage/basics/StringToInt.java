/*
 * StringToInt.java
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
public class StringToInt {
    public static void main(String[] args) {
        StringToInt obj = new StringToInt();
        
        obj.test();
    }
    
    public void test()
    {
        String s = "1";
        System.out.println(s.charAt(0)-'0'+120);
        
        char c = '9';
        System.out.println((int)c);
        
        System.out.println('9'-'0'+1);
        
        System.out.println('9'+1);
        
        System.out.println(Integer.valueOf('9')+1);
        
        System.out.println(Character.valueOf('1')+'2');
    }
}
