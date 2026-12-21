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
public class Practice {
    
    ArrayList<Iterator<Integer>> listOfIterators = new ArrayList<>();

    public static void main(String[] args) {
        List<Integer> v1 = new LinkedList<>();
        v1.add(1);v1.add(2);
        
        List<Integer> v2 = new LinkedList<>();
        v2.add(3);v2.add(4);v2.add(5);v2.add(6);
        
        Practice obj = new Practice(v1, v2);
        while(obj.hasNext())
            System.out.println(obj.next());
    }
    
    public Practice(List<Integer> v1, List<Integer> v2) {
        if(v1 != null && v1.size() != 0)
            listOfIterators.add(v1.iterator());
        
        if(v2 != null && v2.size() != 0)
            listOfIterators.add(v2.iterator());
    }

    public int next() {
        Iterator<Integer> iterator = listOfIterators.remove(0);
        
        int val = iterator.next();
        if(iterator.hasNext())
            listOfIterators.add(iterator);
        
        return val;
    }

    public boolean hasNext() {
        if(listOfIterators.size() == 0)
            return false;
        return true;
    }
}

/**
 * Your ZigzagIterator object will be instantiated and called as such:
 * ZigzagIterator i = new ZigzagIterator(v1, v2);
 * while (i.hasNext()) v[f()] = i.next();
 */