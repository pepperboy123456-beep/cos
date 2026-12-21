/*
 * HashSet_RemoveByValue.java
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

import java.util.HashSet;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class HashSet_RemoveByValue {
    
    Set<String> myHashSet;
    
    public HashSet_RemoveByValue() {
        myHashSet = new HashSet<>();
        
        myHashSet.add( "one" );
        myHashSet.add( "two" );
        myHashSet.add( "three" );
        myHashSet.add( "four" );
        myHashSet.add( "five" );
    }
    
    public static void main(String[] args) {
        HashSet_RemoveByValue obj = new HashSet_RemoveByValue();
        
        obj.test();
        obj.print();
    }
    
    public void test()
    {
        myHashSet.remove(0);
        myHashSet.remove("four");
    }
    
    public void print()
    {
        System.out.println(myHashSet);
    }
}
