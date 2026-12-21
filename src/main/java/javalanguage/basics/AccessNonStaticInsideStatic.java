/*
 * AccessNonStaticInsideStatic.java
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
 * http://stackoverflow.com/questions/43131995/why-is-an-object-needed-to-refer-to-a-class-member-inside-of-a-static-method
 */
public class AccessNonStaticInsideStatic {
    
    public int val;
    
    public AccessNonStaticInsideStatic( int val )
    {
        this.val = val;
    }
    
    /* static methods */
    public static void main(String[] args) {
        AccessNonStaticInsideStatic obj = new AccessNonStaticInsideStatic(5);
        
        System.out.println(obj.val);
        
        //static calling static
        anotherStaticMethod();
        
        //static calling non-static
        obj.aNonStaticMethod();
        
        System.out.println("If a static method, calls a non-static method : you need an object to call it");
        System.out.println("If a non-static method, calls a non-static method : nothing");
        System.out.println("If a static method, calls a static method : nothing");
        System.out.println("If a non-static method, calls a static method : nothing");
    }
    
    public static void anotherStaticMethod()
    {
        System.out.println(new AccessNonStaticInsideStatic(10).val);
    }
    
    /* non-static methods */
    public void aNonStaticMethod()
    {
        System.out.println(val);
        
        //non-static calling non-static
        anotherNonStaticMethod();
        
        //non-static calling static
        anotherStaticMethod();
    }
    
    public void anotherNonStaticMethod()
    {
        System.out.println(val);
    }
}
