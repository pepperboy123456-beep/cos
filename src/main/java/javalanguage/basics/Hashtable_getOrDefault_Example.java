/*
 * Hashtable_getOrDefault_Example.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics;

import java.util.Hashtable;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class Hashtable_getOrDefault_Example {
    public static void main(String[] args) {
        Hashtable_getOrDefault_Example obj = new Hashtable_getOrDefault_Example();
        String[] miamiWinners = { "Tim Mayotte", "Ivan Lendl", "Miloslav Mečíř", "Mats Wilander", "Ivan Lendl",
                "Andre Agassi", "Jim Courier", "Michael Chang", "Pete Sampras", "Pete Sampras", "Andre Agassi",
                "Andre Agassi", "Thomas Muster", "Marcelo Ríos", "Richard Krajicek", "Pete Sampras", "Andre Agassi",
                "Andre Agassi", "Andre Agassi", "Andy Roddick", "Roger Federer", "Roger Federer", "Novak Djokovic",
                "Nikolay Davydenko", "Andy Murray", "Andy Roddick", "Novak Djokovic", "Novak Djokovic", "Andy Murray",
                "Novak Djokovic", "Novak Djokovic", "Novak Djokovic" };
        
        obj.findFrequency( miamiWinners );
    }
    
    public void findFrequency( String[] miamiWinners )
    {
        Hashtable<String, Integer> myHashtable = new Hashtable<>();
        
        for(int i = 0;i<miamiWinners.length;i++)
        {
            String winner = miamiWinners[i];
            myHashtable.put(winner, myHashtable.getOrDefault(winner, 0)+1);
        }
        
        Set<String> keys = myHashtable.keySet();
        for(String key:keys)
        {
            System.out.println(key + " : " + myHashtable.get(key));
        }
    }
}
