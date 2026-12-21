/*
 * PeekingIterator.java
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

import java.util.Iterator;

/**
 * @author aftabhassan
 *
 */
public class Practice implements Iterator<Integer> {
    
    Iterator<Integer> myIterator;
    Integer head;
    
    public Practice(Iterator<Integer> iterator) {
        this.myIterator = iterator;
        this.head = null;
        if(myIterator.hasNext())
            this.head = myIterator.next();
    }
     
    // Returns the next element in the iteration without advancing the iterator.
    public Integer peek() {
        return head;
    }
    
    // hasNext() and next() should behave the same as in the Iterator interface.
    // Override them if needed.
    @Override
    public Integer next() {
       Integer current = head;
       if(myIterator.hasNext())
           this.head = myIterator.next();
       else
           this.head = null;
       
//       this.head = myIterator.next();
       
       return current;
    }
    
    @Override
    public boolean hasNext() {
        return (this.head != null);
    }
    
}
