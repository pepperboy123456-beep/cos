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
public class Practice {
    public static void main(String[] args)
    {
        Practice obj = new Practice();
        
        System.out.println(obj.isStrobogrammatic("818"));
    }
    
    public boolean isStrobogrammatic(String num)
    {
        int low = 0;
        int high = num.length()-1;
        
        while(low <= high)
        {
            if( !(num.charAt(low) == '6' && num.charAt(high) == '9') &&
                !(num.charAt(low) == '8' && num.charAt(high) == '8') &&
                !(num.charAt(low) == '1' && num.charAt(high) == '1') &&
                !(num.charAt(low) == '0' && num.charAt(high) == '0') &&
                !(num.charAt(low) == '9' && num.charAt(high) == '6'))
                return false;
            
            low++;
            high--;
        }
        
        return true;
    }
}
