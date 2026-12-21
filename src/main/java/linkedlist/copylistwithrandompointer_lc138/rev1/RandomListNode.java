/*
 * RandomListNode.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package linkedlist.copylistwithrandompointer_lc138.rev1;

/**
 * @author aftabhassan
 *
 */
public class RandomListNode 
{
    int label;
    RandomListNode next, random;
    public RandomListNode(int x)
    { 
        this.label = x;
    }
    
    @Override
    public String toString()
    {
        return String.valueOf(label);
    }
}
