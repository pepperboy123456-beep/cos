/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.reversevowelsofastring_lc345.rev2;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.reverseVowels("leetcode"));
    }
    
    public String reverseVowels(String s) {
        return reverseVowels(s, 0, s.length()-1);
    }
    
    public String reverseVowels(String s, int low, int high) {
        char[] arr = s.toCharArray();
        while(low < high)
        {
            if(isVowel(s.charAt(low)) && isVowel(s.charAt(high)))
            {
                swap(arr, low, high);
                low++;
                high--;
            }
            
            else if(!isVowel(s.charAt(low)))
                low++;
            
            else if(!isVowel(s.charAt(high)))
                high--;
        }
        
        return String.valueOf(arr);
    }
    
    public boolean isVowel(char c)
    {
        c = Character.toLowerCase(c);
        if(c == 'a' || c == 'e' ||  c == 'i' ||  c == 'o' ||  c == 'u' )
            return true;
        return false;
    }
    
    public void swap(char[] arr, int i, int j)
    {
        char t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }
}
