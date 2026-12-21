/*
 * StaLinkHashSet.java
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

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 *Lessons learnt
 *1. Every iterator needs to have an i/counter
 *2. hasNext() and next() are working on the same. the more you call next(), hasNext() will also show effect
 *since they're working based on the same iterator
 *3. If the collection you implemented has multiple members, the hasNext method's condition should be based on
 *the union of individual iterators
 */
public class StaLinkHashSet<T> implements Iterable<T>{
    
    int addi = 0;
    int deletei = 0;
    Stack<T> stackMember;
    LinkedList<T> linkedListMember;
    HashSet<T> hashSetMember;
    /**
     * 
     */
    public StaLinkHashSet() {
        stackMember = new Stack<T>();
        linkedListMember = new LinkedList<T>();
        hashSetMember = new HashSet<T>();
    }
    
    public void add ( T e )
    {
        switch(addi%3)
        {
            case 0:
                stackMember.push( e );
                break;
            case 1:
                linkedListMember.add( e );
                break;
            case 2:
                hashSetMember.add( e );
                break;                
        }
        addi++;
    }
    
    public T pop()
    {
        switch(deletei%3)
        {
            case 0:
                deletei++;
                return stackMember.pop();
            case 1:
                deletei++;
                return linkedListMember.removeFirst();
            case 2:
                deletei++;
                T removed = hashSetMember.iterator().next();
                hashSetMember.remove( removed );
                return removed;
            default:
                return null;
        }
    }

    /* (non-Javadoc)
     * @see java.lang.Iterable#iterator()
     */
    @Override
    public Iterator<T> iterator() {
        // TODO Auto-generated method stub
        return new StaLinkHashSetItr();
    }
    
    public class StaLinkHashSetItr implements Iterator<T>
    {
        Iterator<T> stackMemberIterator;
        Iterator<T> linkedListMemberIterator;
        Iterator<T> hashSetMemberIterator;
        int i;
        
        /**
         * 
         */
        public StaLinkHashSetItr() {
            stackMemberIterator = stackMember.iterator();
            linkedListMemberIterator = linkedListMember.iterator();
            hashSetMemberIterator = hashSetMember.iterator();
            i = deletei;
        }

        /* (non-Javadoc)
         * @see java.util.Iterator#hasNext()
         */
        @Override
        public boolean hasNext() {
            return stackMemberIterator.hasNext() || stackMemberIterator.hasNext() || hashSetMemberIterator.hasNext();
        }

        /* (non-Javadoc)
         * @see java.util.Iterator#next()
         */
        @Override
        public T next() {
            switch(i%3)
            {
                case 0:
                    i++;
                    return stackMemberIterator.next();
                case 1:
                    i++;
                    return linkedListMemberIterator.next();
                case 2:
                    i++;
                    return hashSetMemberIterator.next();
                default:
                    return null;
            }
        }
        
    }
}
