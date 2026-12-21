/*
 * Bag.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.iterators.zigzagiterator_lc281.iteratorasinnerclass;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * @author aftabhassan
 *
 *1. A class that implements Iterable should implement the iterator() method
 *2. A class that implements Iterator should implement the hasNext(), next() and remove() methods
 */
public class Bag<T> implements Iterable<T>
{
    ArrayList<T> data;
    
    public Bag() {
        data = new ArrayList<>();
    }
    
    public void add(T element)
    {
        data.add(element);
    }
    
    @Override
    public Iterator<T> iterator()
    {
        return new BagIterator<T>();
    }
    
    class BagIterator<T> implements Iterator<T>
    {
        public int index;
        
        public BagIterator() {
            index = 0;
        }
        
        @SuppressWarnings("unchecked")
        @Override
        public T next()
        {
            return (T)(data.get(index++));
        }
        
        @Override
        public boolean hasNext()
        {
            if(index == data.size())
                return false;
            return true;
        }
        
        @Override
        public void remove()
        {
            --index;
            if(index >= 0)
                data.remove(index);
        }
    }
}
