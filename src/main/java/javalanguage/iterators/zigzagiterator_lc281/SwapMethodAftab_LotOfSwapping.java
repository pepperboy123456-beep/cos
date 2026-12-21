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
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class SwapMethodAftab_LotOfSwapping {
    
    Iterator<Integer> i;
    Iterator<Integer> j;
    
    public SwapMethodAftab_LotOfSwapping(List<Integer> v1, List<Integer> v2) {
        i = v1.iterator();
        j = v2.iterator();
    }

    public static void main( String[] args ) {
        List<Integer> v = new ArrayList<>();
        List<Integer> v1 = new ArrayList<>(Arrays.asList( 1,2 ));
        List<Integer> v2 = new ArrayList<>(Arrays.asList( 6,8,9 ));
        SwapMethodAftab_LotOfSwapping i = new SwapMethodAftab_LotOfSwapping(v1, v2);
        while (i.hasNext()) v.add( i.next() );
        
        System.out.println( v );
    }
    
    public int next() {
        Iterator<Integer> temp;
        int toRet = 0;
        if(i.hasNext())
        {
            toRet = i.next();
            temp = i;
            i = j;
            j = temp;
        }
        else
        {
            temp = i;
            i = j;
            j = temp;
            toRet = i.next();
        }
           
        return toRet;
    }

    public boolean hasNext() {
        return i.hasNext() || j.hasNext();
    }
}

/**
 * Your ZigzagIterator object will be instantiated and called as such:
 * ZigzagIterator i = new ZigzagIterator(v1, v2);
 * while (i.hasNext()) v[f()] = i.next();
 */