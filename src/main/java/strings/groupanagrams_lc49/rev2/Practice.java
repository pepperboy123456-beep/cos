/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.groupanagrams_lc49.rev2;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        
        List<List<String>> output = groupAnagrams(strs);
        
        System.out.println(output);
    }
    
    public static List<List<String>> groupAnagrams(String[] strArr)
    {         
        List<List<String>> output = new ArrayList<>();
        
        if(strArr == null || strArr.length == 0)
            return output;
        
        Hashtable<Long, ArrayList<String>> keyTable = new Hashtable<>();
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103};
        
        for(int i = 0; i<strArr.length;i++)
        {
            long key = 1;
            for(int j = 0;j<strArr[i].length();j++)
            {
                char c = strArr[i].charAt(j);
//                key += (c - 'a'); // this would've been enough for small inputs, but different combinations can produce the same sum
                key *= primes[c-'a'];
            }
            
            ArrayList<String> value = keyTable.getOrDefault(key, new ArrayList<>());
            value.add(strArr[i]);
            keyTable.put(key, value);
        }
        
        for(long key : keyTable.keySet())
        {
            output.add(keyTable.get(key));
        }
        return output;
    }
}
