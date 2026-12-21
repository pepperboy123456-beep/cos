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

import java.util.HashSet;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class UsingSet_DoesNotWork_aa_aaa {
    public static void main(String[] args) {
        UsingSet_DoesNotWork_aa_aaa obj = new UsingSet_DoesNotWork_aa_aaa();
        
        System.out.println(obj.findTheDifference("abcd", "abcde"));
    }
    
    public char findTheDifference(String s, String t) {
        Set<Character> set = new HashSet<>();
        
        for(int i = 0;i<s.length();i++)
            set.add(s.charAt(i));
        int size = set.size();
        
        char ch = 'a'; 
        for(int i = 0;i<t.length();i++)
        {
            set.add(t.charAt(i));
            if(set.size() > size)
                return t.charAt(i);
        }
        return ch;
    }
}
