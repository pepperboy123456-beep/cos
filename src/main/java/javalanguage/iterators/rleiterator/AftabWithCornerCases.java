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
public class AftabWithCornerCases {
    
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
        input.add(0);
        input.add(-1);
        input.add(5);
        input.add(6);
        
        AftabWithCornerCases obj = new AftabWithCornerCases();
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
        System.out.println(obj.next());
        System.out.println(obj.next());
        System.out.println(obj.hasNext());
        System.out.println(obj.next());
        System.out.println(obj.next());
        System.out.println(obj.hasNext());
    }
    
    //0000
    //needs illegal argument exception 
    public Integer next()
    {
        if(currentCount < frequency)
        {
            currentCount++;
            return number;
        }
        if(iterator.hasNext())
        {
            frequency = iterator.next();
            if(frequency == 0)
            {
                iterator.next();
                return next();
            }
        }                        
        else
            return null;
            
        if(iterator.hasNext())
            number = iterator.next();         
        else return null;
        
        currentCount = 1;
        return number;
    }
    
    //00
    public boolean hasNext()
    {
        //while loop - points to last which is not 00, or returns false
        //linear line - while loop
        return !(currentCount==frequency && !iterator.hasNext());
    }
}
