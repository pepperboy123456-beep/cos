/*
 * BagDriver.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.iterators.zigzagiterator_lc281.iteratorasinnerclass;

import java.util.Iterator;

/**
 * @author aftabhassan
 *
 */
public class BagDriver {
    
    public static void main(String[] args) {
        
        Bag<Integer> bag = new Bag<>();
        
        /* The T does not mean that, at the same time, it can accept,
         * string and int, and character, and double.
         * 
         * It can accept any ONE of these */
        bag.add(1);
        bag.add(2);
        bag.add(3);
        bag.add(4);
        
        //print
        Iterator<Integer> iterator = bag.iterator();
        while(iterator.hasNext())
            System.out.println(iterator.next());
        System.out.println("");
        
        //remove
        iterator.remove();
        
        //print
        Iterator<Integer> iterator1 = bag.iterator();
        while(iterator1.hasNext())
            System.out.println(iterator1.next());
        System.out.println("");
        
        //add
        bag.add(5);
        bag.add(6);
        bag.add(7);
        
        //print
        Iterator<Integer> iterator2 = bag.iterator();
        while(iterator2.hasNext())
            System.out.println(iterator2.next());
        System.out.println("");
    }
}
