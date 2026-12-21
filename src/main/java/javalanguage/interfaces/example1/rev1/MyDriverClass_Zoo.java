/*
 * MyDriverClass_Zoo.java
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
public class MyDriverClass_Zoo {
    public static void main(String[] args) {
        
        MyClass_Cat cat = new MyClass_Cat();
        MyClass_Dog dog = new MyClass_Dog();
        
        System.out.println("I am the zoo, let's make noise");
        cat.makeSound();
        dog.makeSound();
        System.out.println("");
        
        System.out.println("I am the zoo, let's get run speed");
        cat.getRunSpeed();
        dog.getRunSpeed();
    }
}
