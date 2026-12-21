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
public class Solution_Sol3_DoesNotWork {
    public static void main(String[] args) {
        Solution_Sol3_DoesNotWork obj = new Solution_Sol3_DoesNotWork();
        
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
        
        return computeKey(s) == computeKey(t);
    }
    
    public long computeKey(String str)
    {
        long key = 1; 
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103};
        
        for(int i = 0;i<str.length();i++)
        {
            char c = str.charAt(i);
            key *= primes[c-'a'];
        }
            
        return key;
    }
}
