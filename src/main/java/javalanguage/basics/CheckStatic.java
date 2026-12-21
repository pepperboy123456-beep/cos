package javalanguage.basics;
/*
 * CheckStatic.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */

/**
 * @author aftabhassan
 *
 */
public class CheckStatic {
    public static void main(String[] args) {
        CheckStatic obj = new CheckStatic();
        
        obj.nonStaticMethod();
        obj.staticMethod();
    }
    
    public void nonStaticMethod()
    {
        
    }
    
    public static void staticMethod()
    {
        
    }
}

// From a static method, you cannot call a non-static method, because a non-static method, needs an object for
// getting called

// But from a static method, you can create an object, just like how you do in main