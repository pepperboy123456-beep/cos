/*
 * UsingHashtable.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.groupshiftedstrings_lc249.rev2;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

/**
 * @author aftabhassan
 * 
 * 1. How to create an iterator for a string array
 * 2. putOrDefault in Hashtable
 * 3. iterate through all elements in a Hashtable.
 *      Set<String> keys = log.keySet();
        for(String key : keys)
   4. how to sort a string in java     
 *
 */
public class Practice2 {
    
    public static void main(String[] args) {
//        String[] strings = { "abc", "bcd", "acef", "xyz", "az", "ba", "a", "z" };
        String[] strings = { "az", "ba","c" };
//        String[] strings = { "xyzab", "cdefg" };
        Practice2 obj = new Practice2();
        
//        obj.print(obj.groupStrings(strings));
        System.out.println(obj.groupStrings(strings));
    }
    
    /*
     * Aftab : Always go in positive direction
     * So az will be counted as 0,25
     * ba == 0,-1 , but since we don't want that, make it 0,-1+26 == 0,25 
     */
    public List<List<String>> groupStrings(String[] strings)
    {        
        List<List<String>> output = new ArrayList<>();
        Hashtable<String, ArrayList<String>> myHashtable = new Hashtable<>();
        
        for(String str : strings)
        {
            char prev = str.charAt(0);
            String key = "";
            for(int j = 1;j<str.length();j++)
            {
                char current = str.charAt(j);
                int num = current-prev;
                if(num < 0)
                    num += 26;
                key += num;
                
                prev = current;
            }
            
            ArrayList<String> value = myHashtable.getOrDefault(key, new ArrayList<>());
            value.add(str);
            myHashtable.put(key, value);
        }
        
        for(String key : myHashtable.keySet())
            output.add(myHashtable.get(key));
        
        return output;
    }
    
    public void print(List<List<String>> al)
    {
        for(int i = 0;i<al.size();i++)
        {
            for(int j = 0;j<al.get(i).size();j++)
            {
                System.out.print(al.get(i).get(j) + " ");
            }
            System.out.println("");
        }
    }
}
