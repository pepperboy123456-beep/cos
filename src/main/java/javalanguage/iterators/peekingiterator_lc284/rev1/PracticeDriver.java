/*
 * PracticeDriver.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.iterators.peekingiterator_lc284.rev1;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * @author aftabhassan
 *
 */
public class PracticeDriver {
    
    
    public static void main(String[] args) {
        
        ArrayList<Integer> al = new ArrayList<>();
        al.add(1);al.add(2);al.add(3);
        
        Iterator<Integer> myIterator = al.iterator();        
        Practice obj = new Practice(myIterator);
        
        // 1 2 3
        System.out.println(obj.next());//1
        System.out.println(obj.peek());//2
        System.out.println(obj.next());//2
        System.out.println(obj.next());//3
        System.out.println(obj.hasNext());//false
    }
}
