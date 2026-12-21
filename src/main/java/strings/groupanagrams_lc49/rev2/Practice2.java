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
public class Practice2 {
    public static void main(String[] args) {
        Practice2 obj = new Practice2();
        
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        
        List<List<String>> output = groupAnagrams(strs);
        
        System.out.println(output);
    }
    
    public static List<List<String>> groupAnagrams(String[] strArr)
    {         
        List<List<String>> output = new ArrayList<>();
        
        Hashtable<Integer, ArrayList<String>> myHashtable = new Hashtable<>();
        
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103};
        
        for(int i = 0;i<strArr.length;i++)
        {
            String str = strArr[i];
            
            int num = 1;
            for(int j = 0;j<str.length();j++)
            {
                num *= primes[str.charAt(j)-'a'];
            }
            
            ArrayList<String> value = myHashtable.getOrDefault(num, new ArrayList<>());
            value.add(str);
            myHashtable.put(num, value);
        }
        
        for(Integer key : myHashtable.keySet())
            output.add(myHashtable.get(key));
        
        return output;
    }
}
