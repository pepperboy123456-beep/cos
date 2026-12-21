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
package javalanguage.iterators.flatten2dvector_lc251.rev1;

import java.util.Iterator;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice implements Iterator<Integer> {

    List<List<Integer>> vec2d;
    int i;
    
    public Practice(List<List<Integer>> vec2d) {
        this.vec2d = vec2d;
        this.i = 0;
    }

    @Override
    public Integer next() {
        return vec2d.get(i).remove(0);
    }

    @Override
    public boolean hasNext() {
        while( i!= vec2d.size() && vec2d.get(i).size()==0)
            i++;
        if(i == vec2d.size())
            return false;
        return true;
    }
}

/**
 * Your Vector2D object will be instantiated and called as such:
 * Vector2D i = new Vector2D(vec2d);
 * while (i.hasNext()) v[f()] = i.next();
 */