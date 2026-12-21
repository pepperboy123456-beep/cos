/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.iterators.zigzagiterator_lc281;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class LinkedListMethod_Copied {
    LinkedList<Iterator> list;
    
    public LinkedListMethod_Copied(List<Integer> v1, List<Integer> v2) {
        list = new LinkedList<Iterator>();
        if(!v1.isEmpty()) list.add(v1.iterator());
        if(!v2.isEmpty()) list.add(v2.iterator());
    }
    
    public static void main( String[] args ) {
        List<Integer> v = new ArrayList<>();
        List<Integer> v1 = new ArrayList<>(Arrays.asList( 1,2,3,4 ));
        List<Integer> v2 = new ArrayList<>(Arrays.asList( 100,200,300,400 ));
        LinkedListMethod_Copied i = new LinkedListMethod_Copied(v1, v2);
        while (i.hasNext()) v.add( i.next() );
        
        System.out.println( v );
    }

    public int next() {
        Iterator poll = list.remove();
        int result = (Integer)poll.next();
        if(poll.hasNext()) list.add(poll);
        return result;
    }

    public boolean hasNext() {
        return !list.isEmpty();
    }
}
