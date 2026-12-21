/*
 * Hashtable_Contains_ContainsKey.java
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

/**
 * @author aftabhassan
 *
 */
public class Hashtable_Contains_ContainsKey {
    public static void main(String[] args) {
        Hashtable_Contains_ContainsKey obj = new Hashtable_Contains_ContainsKey();
        
        obj.test();
    }
    
    public void test()
    {
        Hashtable<Integer, String>  myHashtable = new Hashtable<>();
        
        myHashtable.put(1, "abc");
        
        System.out.println("containsKey is for key\ncontainsValue and contains are both the exact same, and for value");
        System.out.println(myHashtable.containsKey(1));
        System.out.println(myHashtable.contains("abc"));
        System.out.println(myHashtable.containsValue("abc"));
    }
}
