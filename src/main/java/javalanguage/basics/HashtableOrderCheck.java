/*
 * HashtableOrderCheck.java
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

import java.util.Hashtable;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class HashtableOrderCheck {
    public static void main(String[] args) {
        
        HashtableOrderCheck obj = new HashtableOrderCheck();
        obj.testOrder();
    }
    
    public void testOrder()
    {
        Hashtable<Integer, Integer> myHashtable = new Hashtable<>();
        
        for(int i = 0;i<10;i++)
            myHashtable.put(i, i);
        
        Set<Integer> keySet = myHashtable.keySet();
        System.out.println(keySet);
    }
}
