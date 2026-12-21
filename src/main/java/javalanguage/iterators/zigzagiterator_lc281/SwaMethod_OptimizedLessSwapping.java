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
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class SwaMethod_OptimizedLessSwapping {
    private Iterator<Integer> i, j, tmp;
    
    public SwaMethod_OptimizedLessSwapping(List<Integer> v1, List<Integer> v2) {
        i = v1.iterator();
        j = v2.iterator();
    }
    
    public static void main( String[] args ) {
        List<Integer> v = new ArrayList<>();
        List<Integer> v1 = new ArrayList<>(Arrays.asList( 1 ));
        List<Integer> v2 = new ArrayList<>(Arrays.asList( 5,6,7,8 ));
        SwaMethod_OptimizedLessSwapping i = new SwaMethod_OptimizedLessSwapping(v1, v2);
        while (i.hasNext()) v.add( i.next() );
        
        System.out.println( v );
    }

    /* No swapping if a list does not contain any elements 
     * Basic idea is that : if it has an element, then you need to swap it, cuz you woud print from this list,
     * so you don't want to print from the same list next time
     * If there is no element, then you don't really need to swap it, you can just reference the next list
     * directly*/
    public int next() {
        if (i.hasNext()) { tmp = j; j = i; i = tmp; }
        int toRet = j.next(); 
        return toRet;
    }

    public boolean hasNext() {
        return i.hasNext() || j.hasNext();
    }
}
