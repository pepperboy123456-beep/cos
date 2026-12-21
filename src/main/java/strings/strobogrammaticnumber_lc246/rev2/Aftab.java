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
package strings.strobogrammaticnumber_lc246.rev2;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args)
    {
        
    }
    
    public boolean isStrobogrammatic(String num)
    {
        if(num == null || num.length() == 0 )
            return false;
        
        int i = 0;
        int j = num.length()-1;
        
        while(i <= j)
        {
           if( (num.charAt(i) == '0' && num.charAt(j) == '0') || (num.charAt(i) == '1' && num.charAt(j) == '1') || (num.charAt(i) == '8' && num.charAt(j) == '8')
                   || (num.charAt(i) == '6' && num.charAt(j) == '9') || (num.charAt(i) == '9' && num.charAt(j) == '6') )
           {
               i++;
               j--;
           }
           else
               return false;
        }
        
        return true;
    }
}
