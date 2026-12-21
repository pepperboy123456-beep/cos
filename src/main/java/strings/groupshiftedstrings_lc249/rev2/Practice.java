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
public class Practice {
    
    public static void main(String[] args) {
//        String[] strings = { "abc", "bcd", "acef", "xyz", "az", "ba", "a", "z" };
        String[] strings = { "az", "ba","c" };
//        String[] strings = { "xyzab", "cdefg" };
        Practice obj = new Practice();
        
        obj.print(obj.groupStrings(strings));
    }
    
    /*
     * Aftab : Always go in positive direction
     * So az will be counted as 0,25
     * ba == 0,-1 , but since we don't want that, make it 0,-1+26 == 0,25 
     */
    public List<List<String>> groupStrings(String[] strings)
    {        
        List<List<String>> output = new ArrayList<>();
        
        if(strings == null || strings.length == 0)
            return output;
        
        Hashtable<String, ArrayList<String>> sequenceTable = new Hashtable<>();
        for(int i = 0;i<strings.length;i++)
        {
            String sequence = "";
            for(int j = 1;j<strings[i].length();j++)
            {
                int offset = strings[i].charAt(j)-strings[i].charAt(j-1);
                if(offset < 0)
                    offset += 26;
                sequence += (char)(offset + 'a');
            }
            ArrayList<String> value = sequenceTable.getOrDefault(sequence, new ArrayList<>());
            value.add(strings[i]);
            sequenceTable.put(sequence, value);
        }
        
        for(String sequenceKey : sequenceTable.keySet())
        {
            output.add(sequenceTable.get(sequenceKey));
        }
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
