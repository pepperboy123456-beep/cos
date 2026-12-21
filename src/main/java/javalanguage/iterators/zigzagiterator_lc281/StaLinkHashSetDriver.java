/*
 * StaLinkHashSetDriver.java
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

import java.util.Iterator;

/**
 * @author aftabhassan
 * 
 */
public class StaLinkHashSetDriver {
    public static void main( String[] args ) {
        
        /* T only means, that it is open to be any type. But at a time, you cannot insert integer,
         * and string, and double. That's a different thing */
        StaLinkHashSet<Integer> staLinkHashSet = new StaLinkHashSet<>();
        
        System.out.println( "After adding..." );
        staLinkHashSet.add( 1 );
        staLinkHashSet.add( 2 );
        staLinkHashSet.add( 3 );
        
        /* Directly using iterator */
        Iterator<Integer> slhIterator = staLinkHashSet.iterator();
        while(slhIterator.hasNext())
            System.out.println( slhIterator.next() );
        
        /* for loop / for each loop indirectly uses iterator */
        for(Integer i : staLinkHashSet)
            System.out.println( i );
        
        System.out.println( "After popping..." );
        staLinkHashSet.pop();
        staLinkHashSet.pop();
        
        /* Directly using iterator */
        slhIterator = staLinkHashSet.iterator();
        while(slhIterator.hasNext())
            System.out.println( slhIterator.next() );
        
        /* for loop / for each loop indirectly uses iterator */
        for(Integer i : staLinkHashSet)
            System.out.println( i );
        
        System.out.println( "done" );
    }
}
