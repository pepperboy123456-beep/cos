/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.iterators.rleiterator;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    
    Iterator<Integer> iterator;
    int frequency;
    int number;
    int currentCount;
    
    public static void main(String[] args) {                       
        ArrayList<Integer> input = new ArrayList<>();
        input.add(1);
        input.add(2);
        input.add(3);
        input.add(4);
        input.add(1);
        input.add(-1);
        input.add(5);
        input.add(6);
        
        Aftab obj = new Aftab();
        obj.iterator = input.iterator();
        
        System.out.println(obj.next());
        System.out.println(obj.next());
        System.out.println(obj.hasNext());
        System.out.println(obj.next());
        System.out.println(obj.next());
        System.out.println(obj.hasNext());
        System.out.println(obj.next());
        System.out.println(obj.next());
        System.out.println(obj.next());
        System.out.println(obj.hasNext());
        System.out.println(obj.next());
        System.out.println(obj.next());
        System.out.println(obj.hasNext());
    }
    
    public int next()
    {
        if(currentCount < frequency)
        {
            currentCount++;
            return number;
        }
        frequency = iterator.next();
        number = iterator.next();
        currentCount = 1;
        return number;
    }
    
    public boolean hasNext()
    {
        return !(currentCount==frequency && !iterator.hasNext());
    }
}
