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
public // Java Iterator interface reference:
//https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html
class PeekingIterator implements Iterator<Integer> {
    
      Iterator<Integer> iterator;
      Integer front;
     
      public PeekingIterator(Iterator<Integer> iterator) {
          // initialize any member here.
          this.iterator = iterator;
          front = null;
          if(iterator.hasNext())
              front = iterator.next();
      }
     
      // Returns the next element in the iteration without advancing the iterator.
      public Integer peek() {
         return front;
      }
     
      // hasNext() and next() should behave the same as in the Iterator interface.
      // Override them if needed.
      @Override
      public Integer next() {
          Integer current = front;
          if(iterator.hasNext())
             front = iterator.next();
          else
             front = null;
          return current;
      }
     
      @Override
      public boolean hasNext() {
          if(front!=null)
              return true;
          return false;
      }
}
