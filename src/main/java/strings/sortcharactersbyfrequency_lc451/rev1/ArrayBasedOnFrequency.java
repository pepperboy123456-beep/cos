/*
 * ArrayBasedOnFrequency.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.sortcharactersbyfrequency_lc451.rev1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class ArrayBasedOnFrequency {
    public static void main(String[] args) {
        ArrayBasedOnFrequency obj = new ArrayBasedOnFrequency();
        
        System.out.println(obj.frequencySort("tree"));
    }
    
    public String frequencySort(String s) {
        
//        Hashtable<Character, Integer> myHashtable = new Hashtable<>();
//        for(int i = 0;i<s.length();i++)
//        {
//            myHashtable.put(s.charAt(i), myHashtable.getOrDefault(s.charAt(i), 0)+1);
//        }
        Map<Character, Integer> myHashtable = new HashMap();
        char[] charArray = s.toCharArray();
        int max = 0;
        for (Character c : charArray)
        {
            if (!myHashtable.containsKey(c))
            {
                myHashtable.put(c, 0);
            }
            myHashtable.put(c, myHashtable.get(c) + 1);
            max = Math.max(max, myHashtable.get(c));
        }
//        List<Character>[] freqArray = buildArray(myHashtable, max);
        
        ArrayList<Character>[] freqArray = new ArrayList[s.length()+1];
        Set<Character> keys = myHashtable.keySet();
        for(Character ch : keys)
        {
            if(freqArray[myHashtable.get(ch)] == null)
                freqArray[myHashtable.get(ch)] = new ArrayList<>();
            freqArray[myHashtable.get(ch)].add(ch);  
        }
        
        String output = "";
        StringBuilder sb = new StringBuilder();
        for(int i = freqArray.length-1;i>=0;i--)
        {
            if(freqArray[i] != null)
            {
                for(int j = 0;j<freqArray[i].size();j++)
                {
                    for(int k = 0;k<myHashtable.get(freqArray[i].get(j));k++)
                    {
                        output += freqArray[i].get(j);
                        sb.append(freqArray[i].get(j));
                    }
                }
            }
        }
        
//        return output;
        return sb.toString();
    }
    
    private List<Character>[] buildArray(Map<Character, Integer> map, int maxCount) {
        List<Character>[] array = new List[maxCount + 1];
        for (Character c : map.keySet()) {
            int count = map.get(c);
            if (array[count] == null) {
                array[count] = new ArrayList();
            }
            array[count].add(c);
        }
        return array;
    }
}
