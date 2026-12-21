/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.validanagram_lc242.rev2;

/**
 * @author aftabhassan
 *
 */
public class Solution_Sol1 {
    public static void main(String[] args) {
        Solution_Sol1 obj = new Solution_Sol1();
        
        System.out.println(obj.isAnagram("ate", "eat"));
        System.out.println(obj.isAnagram("ate", "bte"));
    }
    
    /*
     * Aftab : 
     * Sol1  : the correct solution is to take a boolean array, increment count for s, decrement count for t
     * and one more pass to check if all the a[i] is 0.
     * 
     * Sol 2 : Another solution is sorting
     * 
     * Sol 3 : prime multiplication
     */
    public boolean isAnagram(String s, String t) {
        int[] keys = new int[26];
        
        for(int i = 0;i<s.length();i++)
            keys[s.charAt(i)-'a']++;
        
        for(int i = 0;i<t.length();i++)
            keys[t.charAt(i)-'a']--;
        
        for(int i = 0;i<keys.length;i++)
        {
            if(keys[i] != 0)
                return false;
        }
        return true;
    }
}
