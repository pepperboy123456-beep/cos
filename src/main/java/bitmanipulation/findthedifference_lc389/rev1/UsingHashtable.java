/*
 * UsingSet.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package bitmanipulation.findthedifference_lc389.rev1;

import java.util.Hashtable;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class UsingHashtable {
    public static void main(String[] args) {
        UsingHashtable obj = new UsingHashtable();
        
        System.out.println(obj.findTheDifference("abcd", "abcde"));
    }
    
    public char findTheDifference(String s, String t) {
        Hashtable<Character, Integer> myHashtable = new Hashtable<>();
        
        for(int i = 0;i<s.length();i++)
        {
            if(myHashtable.containsKey(s.charAt(i)))
                myHashtable.put(s.charAt(i), myHashtable.get(s.charAt(i))+1);
            else
                myHashtable.put(s.charAt(i), 1);
        }
        
        for(int i = 0;i<t.length();i++)
        {
            if(myHashtable.containsKey(t.charAt(i)))
                myHashtable.put(t.charAt(i), myHashtable.get(t.charAt(i))+1);
            else
                myHashtable.put(t.charAt(i), 1);
        }
        
        Set<Character> keySet = myHashtable.keySet();
        for(Character ch : keySet)
        {
            if(myHashtable.get(ch)%2 == 1)
                return ch;
        }
        
        return 'a';
    }
}
