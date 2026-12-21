/*
 * ThisWholeCollectionsInterfacesThing.java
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

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 * 
 * https://stackoverflow.com/questions/44425837/assign-object-of-arraylist-to-list
 */
public class ThisWholeCollectionsInterfacesThing {
    
    public static void main(String[] args) {
        // 1. Why does this work. I thought only ArrayList<Integer> al = new ArrayList<>(); would work
        List<Integer> al = new ArrayList<>();
        
        // 2. This would give the error, "Cannot instantiate the type List" because you can only create a new object of a 
        // class, not an Interface
//        List<Integer> al = new List<>();
        
        ThisWholeCollectionsInterfacesThing obj = new ThisWholeCollectionsInterfacesThing();
        
        // 3. obviously works, since al is of type List, so you can receive in method1 as List 
        obj.method1(al);
        
        // 4. Why does this work, al1 is of type ArrayList, but you're receiving as a List inside method1 
        ArrayList<Integer> al1 = new ArrayList<>();
        obj.method1(al1);
    }
    
    // Example 1
    public void method1( List<Integer> al)
    {
        
    }
}
