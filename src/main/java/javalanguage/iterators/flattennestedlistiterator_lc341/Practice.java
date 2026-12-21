/*
 * NestedIterator.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.iterators.flattennestedlistiterator_lc341;

import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return null if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */
public class Practice implements Iterator<Integer> {

    Stack<NestedInteger> stack;
    
    public Practice(List<NestedInteger> nestedList) {
        this.stack = new Stack<>();
        for(int i = 0;i<nestedList.size();i++)
            stack.push(nestedList.get(i));
    }

    @Override
    public Integer next() {
        while(stack.size() > 0)
        {
            if(stack.peek().isInteger())
                return stack.pop().getInteger();
            else
            {
                NestedInteger top = stack.pop();
                for(int i = 0;i<top.getList().size();i++)
                    stack.push(top.getList().get(i));
            }
        }
        return null;
    }

    @Override
    public boolean hasNext() {
        return stack.size()!=0;
    }
}

/**
 * Your NestedIterator object will be instantiated and called as such:
 * NestedIterator i = new NestedIterator(nestedList);
 * while (i.hasNext()) v[f()] = i.next();
 */