/*
 * MyClass.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.interfaces.example1.rev1;

/**
 * @author aftabhassan
 *
 */
public class MyClass_Dog implements MyInterface{

    /* (non-Javadoc)
     * @see javalanguage.interfaces.example1.rev1.MyInterface#makeSound()
     */
    @Override
    public void makeSound() {
        // TODO Auto-generated method stub
        System.out.println("bow!");
    }

    /* (non-Javadoc)
     * @see javalanguage.interfaces.example1.rev1.MyInterface#getRunSpeed()
     */
    @Override
    public void getRunSpeed() {
        // TODO Auto-generated method stub
        System.out.println("I am a dog, I run faster than a cat");
    }
    
    
}
