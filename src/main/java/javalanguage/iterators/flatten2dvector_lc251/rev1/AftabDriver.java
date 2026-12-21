/*
 * AftabDriver.java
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

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class AftabDriver {
    public static void main(String[] args) {
        List<Integer> al1 = new ArrayList<>();
        al1.add(1);al1.add(2);
        
        List<Integer> al2 = new ArrayList<>();
        al2.add(3);
        
        List<Integer> al3 = new ArrayList<>();
        al3.add(4);al3.add(5);al3.add(6);
        
        List<List<Integer>> alal = new ArrayList<List<Integer>>();
        alal.add(al1);
        alal.add(al2);
        alal.add(al3);
        
        Aftab obj = new Aftab(alal);
        while(obj.hasNext())
            System.out.println(obj.next());
    }
}
