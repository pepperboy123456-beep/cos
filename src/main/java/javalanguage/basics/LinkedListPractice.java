/*
 * LinkedListPractice.java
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

import java.util.LinkedList;

/**
 * @author aftabhassan
 *
 */
public class LinkedListPractice {
    public static void main(String[] args) {
        LinkedListPractice obj = new LinkedListPractice();
        
        obj.test();
    }
    
    public void test()
    {
        LinkedList<Integer> ll = new LinkedList<>();
        
        for(int i= 0;i<10;i++)
            ll.add(i+1);
        System.out.println(ll);
        
        ll.add(3, 100);
        System.out.println(ll);
        
        System.out.println(ll.get(4));
        System.out.println(ll);
        
        System.out.println(ll.remove(5));
        System.out.println(ll);
        
        System.out.println(ll);
    }
}
