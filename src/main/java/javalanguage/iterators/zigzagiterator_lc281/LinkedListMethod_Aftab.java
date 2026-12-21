/*
 * First.java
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
 * README AFTAB : http://beginnersbook.com/2013/12/linkedlist-in-java-with-example/
 * You can 
 * addFirst
 * addFirst
 * removeLast
 * removeLast
 * 
 * http://stackoverflow.com/questions/42217979/saving-an-object-of-linkedlist-as-an-interface-object
 *
 */
public class LinkedListMethod_Aftab {
    
    LinkedList<Iterator<Integer>> listOfIterators;
    
    public LinkedListMethod_Aftab(List<Integer> v1, List<Integer> v2) {
        listOfIterators = new LinkedList<>();
        listOfIterators.add( v1.iterator() );
        listOfIterators.add( v2.iterator() );
    }

    public static void main( String[] args ) {
        List<Integer> v = new ArrayList<>();
        List<Integer> v1 = new ArrayList<>(Arrays.asList( ));
        List<Integer> v2 = new ArrayList<>(Arrays.asList( ));
        LinkedListMethod_Aftab i = new LinkedListMethod_Aftab(v1, v2);
        while (i.hasNext()) v.add( i.next() );
        
        System.out.println( v );
    }
    
    public int next() {
        int toRet = 0;
        while(listOfIterators.size() > 0)
        {
            Iterator<Integer> iterator = listOfIterators.removeFirst();
            if(iterator.hasNext())
            {
                toRet = iterator.next();
                
                if(iterator.hasNext())
                    listOfIterators.addLast( iterator );
                
                break;
            }
        }
        return toRet;
    }

    public boolean hasNext() {
        if(listOfIterators.size() > 0)
        {
            for(int i = 0;i<listOfIterators.size();i++)
            {
                if(listOfIterators.get( i ).hasNext())
                    return true;
            }
        }
        return false;
    }
}

/**
 * Your ZigzagIterator object will be instantiated and called as such:
 * ZigzagIterator i = new ZigzagIterator(v1, v2);
 * while (i.hasNext()) v[f()] = i.next();
 */