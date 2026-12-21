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

import java.util.HashSet;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        Practice2 obj = new Practice2();
        
        System.out.println(obj.reverseVowels(" "));
    }
    
    public String reverseVowels(String s) {
        int low = 0;
        int high = s.length()-1;
        
        char[] outputArray = new char[s.length()];
        while(low < high)
        {
            if(isVowel(s.charAt(low)) && isVowel(s.charAt(high)))
            {
                outputArray[high] = s.charAt(low);
                outputArray[low] = s.charAt(high);
                low++;
                high--;
            }
            
            else if(!isVowel(s.charAt(low)) && !isVowel(s.charAt(high)))
            {
                outputArray[high] = s.charAt(high);
                outputArray[low] = s.charAt(low);
                low++;
                high--;
            }
            
            else if(isVowel(s.charAt(low)))
            {
                outputArray[high] = s.charAt(high);
                high--;
            }
                            
            else
            {
                outputArray[low] = s.charAt(low);
                low++;
            }
        }
        
        return String.valueOf(outputArray);
    }
    
    public boolean isVowel(char c)
    {
        c = Character.toLowerCase(c);
        HashSet<Character> vowels = new HashSet<>();
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');
        if(vowels.contains(c))
            return true;
        return false;
    }
}
