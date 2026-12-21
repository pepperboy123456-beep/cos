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
package strings.palindromewithorwithoutspacesorcapitalization.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        String test = "abcbA ";
        
        Solution obj = new Solution();
        
        System.out.println(obj.isPalindrome(test, false, true));
    }
    
    
    public boolean isPalindrome(String source, boolean ignoreCase, boolean ignoreSpaces)
    {        
      // Your code here
       if(source == null || source.length() == 0)
           return true;
    
       int low = 0;
       int high = source.length()-1;
       
       while(low < high)
       {
        if( identical(source.charAt(low), source.charAt(high), ignoreCase) )
        {
            low++;
            high--;   
        }
        
        else if(source.charAt(low) == ' ' && ignoreSpaces == true)
            low++;
            
        else if(source.charAt(high) == ' ' && ignoreSpaces == true)
            high--;
         
        else
            return false;
       }
       
       return true;
      }

  public boolean identical(Character a, Character b, boolean ignoreCase)
  {
   
   if(a == b)
       return true;
       
       // A a
   if(ignoreCase && Character.toLowerCase(a) ==Character.toLowerCase(b))
       return true;
       
   return false;        
  }
}
