/*
 * First.java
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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class First {
    
    int last = 2;
    int i = 0;
    int done = 0;
    List<Integer> v1;
    List<Integer> v2;

    public First(List<Integer> v1, List<Integer> v2) {
        this.v1 = v1;
        this.v2 = v2;
    }

    public static void main( String[] args ) {
        List<Integer> v = new ArrayList<>();
        List<Integer> v1 = new ArrayList<>(Arrays.asList( 1,2 ));
        List<Integer> v2 = new ArrayList<>(Arrays.asList( 6 ));
        First i = new First(v1, v2);
        while (i.hasNext()) v.add( i.next() );
        
        System.out.println( v );
    }
    
    public int next() {
        int currenti = i++;
        if(currenti%2 == 0)
        {
            if(v1.size() > (currenti/2))
            {
                done++;
                return v1.get(currenti/2);
            }
                
            else
            {
                done++;
                return v2.get(i++/2);
            }
                
        }
        else
        {
            if(v2.size() > (currenti/2))
            {
                done++;
                return v2.get(currenti/2);
            }
                
            else
            {
                done++;
                return v1.get(i++/2);
            }
        }
    }

    public boolean hasNext() {
        if(done < v1.size() + v2.size())
            return true;
        return false;
    }
}

/**
 * Your ZigzagIterator object will be instantiated and called as such:
 * ZigzagIterator i = new ZigzagIterator(v1, v2);
 * while (i.hasNext()) v[f()] = i.next();
 */