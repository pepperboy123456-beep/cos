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
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        System.out.println(obj.reverseVowels(".,"));
    }
    
    public String reverseVowels(String s) {
        
        return helper(s.toCharArray(), 0, s.length()-1);
    }
    
    public String helper(char[] s, int low, int high)
    {
        while(low < high)
        {
            while(low < s.length && !isVowel(s[low]))
                low++;
            while(high >= 0 && !isVowel(s[high]))
                high--;
            if(low < high)
            {
                swap(s, low, high);
                low++;
                high--;
            }
        }
        
        return String.valueOf(s);
    }
    
    public boolean isVowel(char ch)
    {
        switch(ch)
        {
            case 'a':
                return true;
            case 'e':
                return true;
            case 'i':
                return true;
            case 'o':
                return true;
            case 'u':
                return true;
            case 'A':
                return true;
            case 'E':
                return true;
            case 'I':
                return true;
            case 'O':
                return true;
            case 'U':
                return true;
            default:
                return false;
        }
    }
    
    public void swap( char[] s, int low, int high )
    {
        char t = s[low];
        s[low] = s[high];
        s[high] = t;
    }
}
