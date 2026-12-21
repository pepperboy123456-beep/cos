/*
 * BoxIterator.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.iterators.zigzagiterator_lc281.iteratorasouterclass;

import java.util.Iterator;

/**
 * @author aftabhassan
 *
 */
public class BoxIterator<T> implements Iterator<T>
{
    public int index;
    private Box<T> box;
    
    public BoxIterator( Box<T> box ) {
        index = 0;
        this.box = box;
    }
    
    @SuppressWarnings("unchecked")
    @Override
    public T next()
    {
        return (T)(box.data.get(index++));
    }
    
    @Override
    public boolean hasNext()
    {
        if(index == box.data.size())
            return false;
        return true;
    }
    
    @Override
    public void remove()
    {
        --index;
        if(index >= 0)
            box.data.remove(index);
    }
}